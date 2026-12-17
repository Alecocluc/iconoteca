package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Travel: ImageVector
    get() {
        if (_Travel != null) {
            return _Travel!!
        }
        _Travel = ImageVector.Builder(
            name = "Travel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 412f)
                lineTo(178f, 297f)
                quadTo(158.11f, 287.65f, 153.56f, 266.83f)
                quadTo(149f, 246f, 164.74f, 229.71f)
                lineTo(178f, 216f)
                quadTo(186f, 208f, 195.53f, 205.5f)
                quadTo(205.06f, 203f, 215f, 205f)
                lineTo(589f, 270f)
                lineTo(722f, 137f)
                quadTo(743f, 116f, 772.5f, 116f)
                quadTo(802f, 116f, 823f, 137f)
                quadTo(844f, 158f, 844f, 187.5f)
                quadTo(844f, 217f, 823f, 238f)
                lineTo(690f, 371f)
                lineTo(755f, 745f)
                quadTo(757f, 754.67f, 754.5f, 764.33f)
                quadTo(752f, 774f, 744f, 782f)
                lineTo(730.29f, 794.79f)
                quadTo(714f, 811f, 693f, 806.5f)
                quadTo(672f, 802f, 663f, 782f)
                lineTo(548f, 512f)
                lineTo(427f, 634f)
                lineTo(450f, 765f)
                quadTo(452f, 773.36f, 449.33f, 781.3f)
                quadTo(446.67f, 789.24f, 440.83f, 795.09f)
                lineTo(426.67f, 809.3f)
                quadTo(415f, 821f, 398.12f, 818.5f)
                quadTo(381.24f, 816f, 373f, 801f)
                lineTo(299f, 661f)
                lineTo(159f, 587f)
                quadTo(144f, 578.76f, 141.5f, 561.88f)
                quadTo(139f, 545f, 150.7f, 533.33f)
                lineTo(164.91f, 519.17f)
                quadTo(170.76f, 513.33f, 178.7f, 510.67f)
                quadTo(186.64f, 508f, 195f, 510f)
                lineTo(326f, 533f)
                lineTo(448f, 412f)
                close()
            }
        }.build()
        return _Travel!!
    }

@Suppress("ObjectPropertyName")
private var _Travel: ImageVector? = null
