package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShoppingCart: ImageVector
    get() {
        if (_ShoppingCart != null) {
            return _ShoppingCart!!
        }
        _ShoppingCart = ImageVector.Builder(
            name = "ShoppingCart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 857.79f)
                quadTo(215f, 836.58f, 215f, 806.79f)
                quadTo(215f, 777f, 236.21f, 756f)
                quadTo(257.42f, 735f, 287.21f, 735f)
                quadTo(317f, 735f, 338f, 756.21f)
                quadTo(359f, 777.42f, 359f, 807.21f)
                quadTo(359f, 837f, 337.79f, 858f)
                quadTo(316.58f, 879f, 286.79f, 879f)
                quadTo(257f, 879f, 236f, 857.79f)
                close()
                moveTo(636f, 857.79f)
                quadTo(615f, 836.58f, 615f, 806.79f)
                quadTo(615f, 777f, 636.21f, 756f)
                quadTo(657.42f, 735f, 687.21f, 735f)
                quadTo(717f, 735f, 738f, 756.21f)
                quadTo(759f, 777.42f, 759f, 807.21f)
                quadTo(759f, 837f, 737.79f, 858f)
                quadTo(716.58f, 879f, 686.79f, 879f)
                quadTo(657f, 879f, 636f, 857.79f)
                close()
                moveTo(235f, 219f)
                lineTo(345f, 447f)
                lineTo(633f, 447f)
                lineTo(758f, 219f)
                lineTo(235f, 219f)
                close()
                moveTo(205f, 159f)
                lineTo(794.07f, 159f)
                quadTo(817.04f, 159f, 829.02f, 180f)
                quadTo(841f, 201f, 829f, 222f)
                lineTo(694f, 465f)
                quadTo(683f, 484f, 665.44f, 495.5f)
                quadTo(647.88f, 507f, 627f, 507f)
                lineTo(324f, 507f)
                lineTo(268f, 611f)
                lineTo(729f, 611f)
                quadTo(741.75f, 611f, 750.38f, 619.68f)
                quadTo(759f, 628.35f, 759f, 641.18f)
                quadTo(759f, 654f, 750.38f, 662.5f)
                quadTo(741.75f, 671f, 729f, 671f)
                lineTo(277f, 671f)
                quadTo(235f, 671f, 216.5f, 643f)
                quadTo(198f, 615f, 217f, 580f)
                lineTo(281f, 462f)
                lineTo(129f, 140f)
                lineTo(81f, 140f)
                quadTo(68.25f, 140f, 59.63f, 131.32f)
                quadTo(51f, 122.65f, 51f, 109.82f)
                quadTo(51f, 97f, 59.63f, 88.5f)
                quadTo(68.25f, 80f, 81f, 80f)
                lineTo(149f, 80f)
                quadTo(158f, 80f, 165.2f, 84.43f)
                quadTo(172.4f, 88.87f, 176f, 97f)
                lineTo(205f, 159f)
                close()
                moveTo(345f, 447f)
                lineTo(633f, 447f)
                lineTo(345f, 447f)
                close()
            }
        }.build()
        return _ShoppingCart!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCart: ImageVector? = null
