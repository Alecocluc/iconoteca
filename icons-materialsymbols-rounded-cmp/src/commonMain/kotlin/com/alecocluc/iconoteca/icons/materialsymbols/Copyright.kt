package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Copyright: ImageVector
    get() {
        if (_Copyright != null) {
            return _Copyright!!
        }
        _Copyright = ImageVector.Builder(
            name = "Copyright",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(480.5f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 479.5f)
                quadTo(820f, 338f, 721.19f, 239f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480.5f, 820f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(393f, 640f)
                lineTo(566f, 640f)
                quadTo(580f, 640f, 586.5f, 630.51f)
                quadTo(593f, 621.02f, 593f, 607f)
                lineTo(593f, 564f)
                quadTo(593f, 551.25f, 584.32f, 542.62f)
                quadTo(575.65f, 534f, 562.82f, 534f)
                quadTo(550f, 534f, 541.5f, 542.62f)
                quadTo(533f, 551.25f, 533f, 564f)
                lineTo(533f, 580f)
                lineTo(426f, 580f)
                lineTo(426f, 380f)
                lineTo(533f, 380f)
                lineTo(533f, 397f)
                quadTo(533f, 409.75f, 541.68f, 418.37f)
                quadTo(550.35f, 427f, 563.18f, 427f)
                quadTo(576f, 427f, 584.5f, 418.37f)
                quadTo(593f, 409.75f, 593f, 397f)
                lineTo(593f, 354f)
                quadTo(593f, 339.55f, 586.5f, 329.78f)
                quadTo(580f, 320f, 566f, 320f)
                lineTo(393f, 320f)
                quadTo(379f, 320f, 372.5f, 329.78f)
                quadTo(366f, 339.55f, 366f, 354f)
                lineTo(366f, 607f)
                quadTo(366f, 621.02f, 372.5f, 630.51f)
                quadTo(379f, 640f, 393f, 640f)
                close()
            }
        }.build()
        return _Copyright!!
    }

@Suppress("ObjectPropertyName")
private var _Copyright: ImageVector? = null
