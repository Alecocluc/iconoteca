package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatColorReset: ImageVector
    get() {
        if (_FormatColorReset != null) {
            return _FormatColorReset!!
        }
        _FormatColorReset = ImageVector.Builder(
            name = "FormatColorReset",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(757f, 684f)
                lineTo(316f, 243f)
                lineTo(480f, 80f)
                lineTo(705f, 302f)
                quadTo(749f, 346f, 774.5f, 403f)
                quadTo(800f, 460f, 800f, 526f)
                quadTo(800f, 565f, 788f, 607f)
                quadTo(776f, 649f, 757f, 684f)
                close()
                moveTo(806f, 904f)
                lineTo(676f, 774f)
                quadTo(638f, 805f, 586f, 822.5f)
                quadTo(534f, 840f, 480f, 840f)
                quadTo(348f, 840f, 254f, 748.5f)
                quadTo(160f, 657f, 160f, 525f)
                quadTo(160f, 468f, 177f, 419f)
                quadTo(194f, 370f, 230f, 328f)
                lineTo(57f, 155f)
                lineTo(100f, 112f)
                lineTo(849f, 861f)
                lineTo(806f, 904f)
                close()
            }
        }.build()
        return _FormatColorReset!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorReset: ImageVector? = null
