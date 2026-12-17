package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShoppingCartOff: ImageVector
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
                lineTo(546f, 448f)
                lineTo(631f, 448f)
                lineTo(757f, 220f)
                lineTo(316f, 220f)
                lineTo(256f, 160f)
                lineTo(785f, 160f)
                quadTo(811f, 160f, 823f, 181.5f)
                quadTo(835f, 203f, 821f, 228f)
                lineTo(680f, 484f)
                quadTo(674.13f, 495.43f, 665.07f, 501.71f)
                quadTo(656f, 508f, 640f, 508f)
                close()
                moveTo(286.79f, 879f)
                quadTo(257f, 879f, 236f, 857.79f)
                quadTo(215f, 836.58f, 215f, 806.79f)
                quadTo(215f, 777f, 236.21f, 756f)
                quadTo(257.42f, 735f, 287.21f, 735f)
                quadTo(317f, 735f, 338f, 756.21f)
                quadTo(359f, 777.42f, 359f, 807.21f)
                quadTo(359f, 837f, 337.79f, 858f)
                quadTo(316.58f, 879f, 286.79f, 879f)
                close()
                moveTo(851f, 925f)
                lineTo(595f, 671f)
                lineTo(277f, 671f)
                quadTo(239f, 671f, 221f, 643.5f)
                quadTo(203f, 616f, 222f, 584f)
                lineTo(292f, 467f)
                lineTo(206f, 280f)
                lineTo(46f, 120f)
                lineTo(89f, 77f)
                lineTo(894f, 882f)
                lineTo(851f, 925f)
                close()
                moveTo(535f, 611f)
                lineTo(434f, 507f)
                lineTo(339f, 507f)
                lineTo(276f, 611f)
                lineTo(535f, 611f)
                close()
                moveTo(631f, 448f)
                lineTo(546f, 448f)
                lineTo(631f, 448f)
                close()
                moveTo(637.5f, 857.79f)
                quadTo(616f, 836.58f, 616f, 806.79f)
                quadTo(616f, 777f, 637.5f, 756f)
                quadTo(659f, 735f, 688f, 735f)
                quadTo(717f, 735f, 738.5f, 756.21f)
                quadTo(760f, 777.42f, 760f, 807.21f)
                quadTo(760f, 837f, 738.5f, 858f)
                quadTo(717f, 879f, 688f, 879f)
                quadTo(659f, 879f, 637.5f, 857.79f)
                close()
            }
        }.build()
        return _ShoppingCartOff!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartOff: ImageVector? = null
