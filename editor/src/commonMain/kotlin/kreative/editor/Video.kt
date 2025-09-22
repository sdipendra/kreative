package kreative.editor

interface Video {
    val fps: Int
    val height: Int
    val width: Int
    val frameCount: Int

    fun color(x: Int, y: Int, frame: Int): Color
}
