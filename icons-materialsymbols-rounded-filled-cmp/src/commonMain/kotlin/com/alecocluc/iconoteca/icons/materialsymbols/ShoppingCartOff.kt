package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShoppingCartOff: ImageVector
    get() {
        if (_ShoppingCartOff != null) {
            return _ShoppingCartOff!!
        }
        _ShoppingCartOff = ImageVector.Builder(
            name = "ShoppingCartOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 508f)
                lineTo(605f, 508f)
                lineTo(256f, 160f)
                lineTo(785f, 160f)
                quadTo(811f, 160f, 823f, 181.5f)
                quadTo(835f, 203f, 821f, 228f)
                lineTo(680f, 484f)
                quadTo(674f, 495f, 665f, 501.5f)
                quadTo(656f, 508f, 640f, 508f)
                close()
                moveTo(287f, 879f)
                quadTo(258f, 879f, 236.5f, 858f)
                quadTo(215f, 837f, 215f, 807f)
                quadTo(215f, 777f, 236.5f, 756f)
                quadTo(258f, 735f, 287f, 735f)
                quadTo(316f, 735f, 337.5f, 756f)
                quadTo(359f, 777f, 359f, 807f)
                quadTo(359f, 837f, 337.5f, 858f)
                quadTo(316f, 879f, 287f, 879f)
                close()
                moveTo(830f, 904f)
                lineTo(595f, 671f)
                lineTo(277f, 671f)
                quadTo(239f, 671f, 221f, 643.5f)
                quadTo(203f, 616f, 222f, 584f)
                lineTo(292f, 467f)
                lineTo(206f, 280f)
                lineTo(67f, 141f)
                quadTo(58f, 132f, 58.5f, 120f)
                quadTo(59f, 108f, 68f, 99f)
                quadTo(77f, 90f, 89.5f, 90f)
                quadTo(102f, 90f, 111f, 99f)
                lineTo(873f, 861f)
                quadTo(882f, 870f, 881.5f, 882.5f)
                quadTo(881f, 895f, 872f, 904f)
                quadTo(863f, 913f, 851f, 913f)
                quadTo(839f, 913f, 830f, 904f)
                close()
                moveTo(637.5f, 858f)
                quadTo(616f, 837f, 616f, 807f)
                quadTo(616f, 777f, 637.5f, 756f)
                quadTo(659f, 735f, 688f, 735f)
                quadTo(717f, 735f, 738.5f, 756f)
                quadTo(760f, 777f, 760f, 807f)
                quadTo(760f, 837f, 738.5f, 858f)
                quadTo(717f, 879f, 688f, 879f)
                quadTo(659f, 879f, 637.5f, 858f)
                close()
            }
        }.build()
        return _ShoppingCartOff!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartOff: ImageVector? = null
