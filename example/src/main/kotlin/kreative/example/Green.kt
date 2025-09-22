package kreative.example

import kreative.editor.Color
import kreative.editor.JCodecSink
import kreative.editor.Sink
import kreative.editor.SolidColorVideo

fun main(args: Array<String>) {
    val outputFilePath = args[0]

    val sink: Sink = JCodecSink()
    val video = SolidColorVideo(
        color = Color(0x0000ff00),
        fps = 30,
        height = 1920,
        width = 1080,
        frameCount = 300,
    )

    sink.render(video, outputFilePath)
}
