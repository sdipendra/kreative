package kreative.example

import kreative.editor.Color
import kreative.editor.JCodecSink
import kreative.editor.Sink
import kreative.editor.Video

fun main(args: Array<String>) {
    val outputFilePath = args[0]

    val sink: Sink = JCodecSink()
    val video = object : Video {
        override val fps: Int = 30
        override val height: Int = 1920
        override val width: Int = 1080
        override val frameCount: Int = 300

        override fun color(x: Int, y: Int, frame: Int) = Color(0x00000000)
    }

    sink.render(video, outputFilePath)
}
