package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AutoStories: ImageVector
    get() {
        if (_AutoStories != null) {
            return _AutoStories!!
        }
        _AutoStories = ImageVector.Builder(
            name = "AutoStories",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 800f)
                quadTo(432f, 762f, 376f, 741f)
                quadTo(320f, 720f, 260f, 720f)
                quadTo(199.95f, 720f, 143.98f, 740.5f)
                quadTo(88f, 761f, 40f, 796f)
                lineTo(40f, 221f)
                quadTo(90f, 191f, 145.5f, 175.5f)
                quadTo(201f, 160f, 260f, 160f)
                quadTo(318f, 160f, 374f, 175f)
                quadTo(430f, 190f, 480f, 220f)
                lineTo(480f, 726f)
                quadTo(530f, 694.03f, 585.5f, 677.02f)
                quadTo(641f, 660f, 700f, 660f)
                quadTo(741.77f, 660f, 782.39f, 668f)
                quadTo(823f, 676f, 860f, 696f)
                lineTo(860f, 191f)
                quadTo(875.58f, 196.88f, 890.79f, 204.44f)
                quadTo(906f, 212f, 920f, 221f)
                lineTo(920f, 796f)
                quadTo(872f, 761f, 816.02f, 740.5f)
                quadTo(760.05f, 720f, 700f, 720f)
                quadTo(640f, 720f, 584f, 741f)
                quadTo(528f, 762f, 480f, 800f)
                close()
                moveTo(540f, 633f)
                lineTo(540f, 280f)
                lineTo(800f, 20f)
                lineTo(800f, 407f)
                lineTo(540f, 633f)
                close()
                moveTo(420f, 696f)
                lineTo(420f, 257f)
                quadTo(383f, 237f, 342.5f, 228.5f)
                quadTo(302f, 220f, 260f, 220f)
                quadTo(218f, 220f, 178f, 228.5f)
                quadTo(138f, 237f, 100f, 256f)
                lineTo(100f, 696f)
                quadTo(138f, 677f, 178f, 668.5f)
                quadTo(218f, 660f, 260f, 660f)
                quadTo(302f, 660f, 342f, 668.5f)
                quadTo(382f, 677f, 420f, 696f)
                close()
                moveTo(420f, 696f)
                lineTo(420f, 257f)
                lineTo(420f, 696f)
                close()
            }
        }.build()
        return _AutoStories!!
    }

@Suppress("ObjectPropertyName")
private var _AutoStories: ImageVector? = null
