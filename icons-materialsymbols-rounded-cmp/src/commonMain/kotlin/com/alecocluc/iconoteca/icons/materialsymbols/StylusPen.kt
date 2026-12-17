package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StylusPen: ImageVector
    get() {
        if (_StylusPen != null) {
            return _StylusPen!!
        }
        _StylusPen = ImageVector.Builder(
            name = "StylusPen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253f, 596f)
                lineTo(336f, 297f)
                quadTo(339f, 287f, 347f, 281f)
                quadTo(355f, 275f, 365f, 275f)
                lineTo(408f, 275f)
                lineTo(408f, 228f)
                quadTo(408f, 222f, 409.5f, 216f)
                quadTo(411f, 210f, 413f, 204f)
                lineTo(464f, 87f)
                quadTo(466f, 84f, 468.5f, 82f)
                quadTo(471f, 80f, 475f, 80f)
                lineTo(485f, 80f)
                quadTo(489f, 80f, 491.5f, 82f)
                quadTo(494f, 84f, 496f, 87f)
                lineTo(547f, 204f)
                quadTo(549f, 210f, 550.5f, 216f)
                quadTo(552f, 222f, 552f, 228f)
                lineTo(552f, 275f)
                lineTo(595f, 275f)
                quadTo(605f, 275f, 613f, 281f)
                quadTo(621f, 287f, 624f, 297f)
                lineTo(707f, 596f)
                quadTo(711f, 610f, 702f, 622f)
                quadTo(693f, 634f, 678f, 634f)
                lineTo(282f, 634f)
                quadTo(267f, 634f, 258f, 622f)
                quadTo(249f, 610f, 253f, 596f)
                close()
                moveTo(322f, 574f)
                lineTo(638f, 574f)
                lineTo(573f, 335f)
                lineTo(387f, 335f)
                lineTo(322f, 574f)
                close()
                moveTo(322f, 574f)
                lineTo(638f, 574f)
                lineTo(322f, 574f)
                close()
                moveTo(203f, 840f)
                quadTo(187f, 840f, 178.5f, 827.5f)
                quadTo(170f, 815f, 175f, 800f)
                lineTo(181f, 783f)
                quadTo(189f, 761f, 208f, 747.5f)
                quadTo(227f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733f, 734f, 752f, 747.5f)
                quadTo(771f, 761f, 779f, 783f)
                lineTo(785f, 800f)
                quadTo(790f, 815f, 781.5f, 827.5f)
                quadTo(773f, 840f, 757f, 840f)
                lineTo(203f, 840f)
                close()
            }
        }.build()
        return _StylusPen!!
    }

@Suppress("ObjectPropertyName")
private var _StylusPen: ImageVector? = null
