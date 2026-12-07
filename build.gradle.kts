mapOf("scoreCard" to "music", "scoreWeatherCard" to "weather", "scoreDeliveryCard" to "delivery").forEach { (taskName, card) ->
    tasks.register<Exec>(taskName) {
        group = "workshop"
        description = "Render the $card card Preview and open its visual score."
        workingDir(rootDir)
        val python = providers.gradleProperty("cardPython").getOrElse(
            if (System.getProperty("os.name").startsWith("Windows")) "python" else "python3"
        )
        commandLine(python, "scripts/score_card.py", "--card", card)
        if (providers.gradleProperty("cardScoreNoOpen").isPresent) {
            args("--no-open")
        }
    }
}
