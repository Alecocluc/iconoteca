package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShapeLine: ImageVector
    get() {
        if (_ShapeLine != null) {
            return _ShapeLine!!
        }
        _ShapeLine = ImageVector.Builder(
            name = "ShapeLine",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 440f)
                quadTo(157f, 440f, 98.5f, 381.5f)
                quadTo(40f, 323f, 40f, 240f)
                quadTo(40f, 156f, 98.5f, 98f)
                quadTo(157f, 40f, 240f, 40f)
                quadTo(324f, 40f, 382f, 98f)
                quadTo(440f, 156f, 440f, 240f)
                quadTo(440f, 323f, 382f, 381.5f)
                quadTo(324f, 440f, 240f, 440f)
                close()
                moveTo(240f, 380f)
                quadTo(299.5f, 380f, 339.75f, 339.17f)
                quadTo(380f, 298.33f, 380f, 240f)
                quadTo(380f, 180.5f, 339.75f, 140.25f)
                quadTo(299.5f, 100f, 240f, 100f)
                quadTo(181.67f, 100f, 140.83f, 140.25f)
                quadTo(100f, 180.5f, 100f, 240f)
                quadTo(100f, 298.33f, 140.83f, 339.17f)
                quadTo(181.67f, 380f, 240f, 380f)
                close()
                moveTo(620f, 920f)
                quadTo(595.25f, 920f, 577.63f, 902.37f)
                quadTo(560f, 884.75f, 560f, 860f)
                lineTo(560f, 620f)
                quadTo(560f, 595.25f, 577.63f, 577.62f)
                quadTo(595.25f, 560f, 620f, 560f)
                lineTo(860f, 560f)
                quadTo(884.75f, 560f, 902.38f, 577.62f)
                quadTo(920f, 595.25f, 920f, 620f)
                lineTo(920f, 860f)
                quadTo(920f, 884.75f, 902.38f, 902.37f)
                quadTo(884.75f, 920f, 860f, 920f)
                lineTo(620f, 920f)
                close()
                moveTo(620f, 860f)
                lineTo(860f, 860f)
                lineTo(860f, 620f)
                lineTo(620f, 620f)
                lineTo(620f, 860f)
                close()
                moveTo(740f, 740f)
                close()
                moveTo(240f, 240f)
                close()
                moveTo(715f, 288f)
                lineTo(288f, 714f)
                quadTo(295f, 726f, 298.5f, 739.65f)
                quadTo(302f, 753.3f, 302f, 768f)
                quadTo(302f, 813f, 270f, 845.5f)
                quadTo(238f, 878f, 192.05f, 878f)
                quadTo(147f, 878f, 114.5f, 845.5f)
                quadTo(82f, 813f, 82f, 767.95f)
                quadTo(82f, 722f, 114.5f, 690f)
                quadTo(147f, 658f, 192f, 658f)
                quadTo(206.7f, 658f, 220.35f, 661.5f)
                quadTo(234f, 665f, 246f, 672f)
                lineTo(672f, 245f)
                quadTo(665f, 233f, 661.5f, 219.5f)
                quadTo(658f, 206f, 658f, 192f)
                quadTo(658f, 146f, 690.5f, 114f)
                quadTo(723f, 82f, 768.05f, 82f)
                quadTo(814f, 82f, 846f, 114f)
                quadTo(878f, 146f, 878f, 191.95f)
                quadTo(878f, 237f, 846f, 269.5f)
                quadTo(814f, 302f, 768f, 302f)
                quadTo(754f, 302f, 740.5f, 298.5f)
                quadTo(727f, 295f, 715f, 288f)
                close()
            }
        }.build()
        return _ShapeLine!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeLine: ImageVector? = null
