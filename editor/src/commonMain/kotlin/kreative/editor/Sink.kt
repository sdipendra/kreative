package kreative.editor

interface Sink {
    fun render(
        video: Video,
        outputPath: String,
    )
}
