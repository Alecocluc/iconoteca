package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FilePng: ImageVector
    get() {
        if (_FilePng != null) {
            return _FilePng!!
        }
        _FilePng = ImageVector.Builder(
            name = "FilePng",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 476f)
                lineTo(250f, 405f)
                lineTo(306f, 405f)
                lineTo(306f, 476f)
                lineTo(250f, 476f)
                close()
                moveTo(633f, 603f)
                lineTo(726f, 603f)
                lineTo(760f, 569f)
                lineTo(760f, 480f)
                lineTo(712f, 480f)
                lineTo(712f, 555f)
                lineTo(647f, 555f)
                lineTo(647f, 405f)
                lineTo(760f, 405f)
                lineTo(760f, 357f)
                lineTo(633f, 357f)
                lineTo(599f, 391f)
                lineTo(599f, 569f)
                lineTo(633f, 603f)
                close()
                moveTo(200f, 603f)
                lineTo(250f, 603f)
                lineTo(250f, 524f)
                lineTo(334f, 524f)
                lineTo(356f, 501f)
                lineTo(356f, 379f)
                lineTo(334f, 357f)
                lineTo(200f, 357f)
                lineTo(200f, 603f)
                close()
                moveTo(396f, 603f)
                lineTo(441f, 603f)
                lineTo(441f, 455f)
                lineTo(509f, 603f)
                lineTo(559f, 603f)
                lineTo(559f, 357f)
                lineTo(514f, 357f)
                lineTo(514f, 501f)
                lineTo(446f, 357f)
                lineTo(396f, 357f)
                lineTo(396f, 603f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _FilePng!!
    }

@Suppress("ObjectPropertyName")
private var _FilePng: ImageVector? = null
