package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FormatColorReset: ImageVector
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
                moveTo(800f, 525f)
                quadTo(800f, 564f, 788f, 606.5f)
                quadTo(776f, 649f, 757f, 684f)
                lineTo(712f, 639f)
                quadTo(724f, 615f, 732f, 582f)
                quadTo(740f, 549f, 740f, 525f)
                quadTo(740f, 475f, 718f, 426f)
                quadTo(696f, 377f, 661f, 343f)
                lineTo(480f, 164f)
                lineTo(359f, 286f)
                lineTo(316f, 243f)
                lineTo(480f, 80f)
                lineTo(705f, 302f)
                quadTo(749f, 346f, 774.5f, 404f)
                quadTo(800f, 462f, 800f, 525f)
                close()
                moveTo(806f, 904f)
                lineTo(676f, 774f)
                quadTo(637f, 806f, 585.5f, 823f)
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
                moveTo(480f, 780f)
                quadTo(526f, 780f, 565.5f, 768f)
                quadTo(605f, 756f, 634f, 731f)
                lineTo(273f, 370f)
                quadTo(249f, 399f, 234.5f, 437.5f)
                quadTo(220f, 476f, 220f, 525f)
                quadTo(220f, 632f, 296.5f, 706f)
                quadTo(373f, 780f, 480f, 780f)
                close()
                moveTo(454f, 538f)
                close()
                moveTo(556f, 442f)
                close()
            }
        }.build()
        return _FormatColorReset!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorReset: ImageVector? = null
