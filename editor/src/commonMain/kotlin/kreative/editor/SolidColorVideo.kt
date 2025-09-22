package kreative.editor

class SolidColorVideo(
    private val color: Color,
    override val fps: Int,
    override val height: Int,
    override val width: Int,
    override val frameCount: Int,
) : Video {
    override fun color(x: Int, y: Int, frame: Int) = color
}
