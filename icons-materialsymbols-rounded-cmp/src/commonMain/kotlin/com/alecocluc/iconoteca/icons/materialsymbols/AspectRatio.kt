package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AspectRatio: ImageVector
    get() {
        if (_AspectRatio != null) {
            return _AspectRatio!!
        }
        _AspectRatio = ImageVector.Builder(
            name = "AspectRatio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(708f, 626f)
                lineTo(607f, 626f)
                quadTo(594.25f, 626f, 585.63f, 634.68f)
                quadTo(577f, 643.35f, 577f, 656.18f)
                quadTo(577f, 669f, 585.63f, 677.5f)
                quadTo(594.25f, 686f, 607f, 686f)
                lineTo(738f, 686f)
                quadTo(750.75f, 686f, 759.38f, 677.37f)
                quadTo(768f, 668.75f, 768f, 656f)
                lineTo(768f, 522f)
                quadTo(768f, 509.25f, 759.32f, 500.62f)
                quadTo(750.65f, 492f, 737.82f, 492f)
                quadTo(725f, 492f, 716.5f, 500.62f)
                quadTo(708f, 509.25f, 708f, 522f)
                lineTo(708f, 626f)
                close()
                moveTo(253f, 334f)
                lineTo(354f, 334f)
                quadTo(366.75f, 334f, 375.38f, 325.32f)
                quadTo(384f, 316.65f, 384f, 303.82f)
                quadTo(384f, 291f, 375.38f, 282.5f)
                quadTo(366.75f, 274f, 354f, 274f)
                lineTo(223f, 274f)
                quadTo(210.25f, 274f, 201.63f, 282.62f)
                quadTo(193f, 291.25f, 193f, 304f)
                lineTo(193f, 438f)
                quadTo(193f, 450.75f, 201.68f, 459.37f)
                quadTo(210.35f, 468f, 223.18f, 468f)
                quadTo(236f, 468f, 244.5f, 459.37f)
                quadTo(253f, 450.75f, 253f, 438f)
                lineTo(253f, 334f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
        return _AspectRatio!!
    }

@Suppress("ObjectPropertyName")
private var _AspectRatio: ImageVector? = null
