package kreative.editor

import org.jcodec.api.awt.AWTSequenceEncoder
import java.awt.image.BufferedImage
import java.io.File

class JCodecSink : Sink {
    override fun render(
        video: Video,
        outputPath: String,
    ) {
        val outputFile = File(outputPath)

        val encoder = AWTSequenceEncoder.createSequenceEncoder(outputFile, video.fps)
        val frame = BufferedImage(video.width, video.height, BufferedImage.TYPE_3BYTE_BGR)

        // Encode N identical black frames to reach the target duration
        repeat(video.frameCount) { frameIndex ->
            for (y in 0 until video.height) {
                for (x in 0 until video.width) {
                    frame.setRGB(x, y, video.color(x, y, frameIndex).value)
                }
            }

            encoder.encodeImage(frame)
        }

        // Finalize MP4
        encoder.finish()
    }
}