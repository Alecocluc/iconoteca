package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Store: ImageVector
    get() {
        if (_Store != null) {
            return _Store!!
        }
        _Store = ImageVector.Builder(
            name = "Store",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(195f, 167f)
                lineTo(767f, 167f)
                quadTo(779.75f, 167f, 788.38f, 175.68f)
                quadTo(797f, 184.35f, 797f, 197.18f)
                quadTo(797f, 210f, 788.38f, 218.5f)
                quadTo(779.75f, 227f, 767f, 227f)
                lineTo(195f, 227f)
                quadTo(182.25f, 227f, 173.63f, 218.32f)
                quadTo(165f, 209.65f, 165f, 196.82f)
                quadTo(165f, 184f, 173.63f, 175.5f)
                quadTo(182.25f, 167f, 195f, 167f)
                close()
                moveTo(200f, 794f)
                quadTo(187.25f, 794f, 178.63f, 785.37f)
                quadTo(170f, 776.75f, 170f, 764f)
                lineTo(170f, 549f)
                lineTo(145f, 549f)
                quadTo(130.86f, 549f, 121.93f, 538f)
                quadTo(113f, 527f, 116f, 513f)
                lineTo(160f, 311f)
                quadTo(162f, 300f, 170.25f, 293.5f)
                quadTo(178.5f, 287f, 189f, 287f)
                lineTo(772f, 287f)
                quadTo(782.5f, 287f, 790.75f, 293.5f)
                quadTo(799f, 300f, 801f, 311f)
                lineTo(845f, 513f)
                quadTo(848f, 527f, 839.07f, 538f)
                quadTo(830.14f, 549f, 816f, 549f)
                lineTo(791f, 549f)
                lineTo(791f, 764f)
                quadTo(791f, 776.75f, 782.32f, 785.37f)
                quadTo(773.65f, 794f, 760.82f, 794f)
                quadTo(748f, 794f, 739.5f, 785.37f)
                quadTo(731f, 776.75f, 731f, 764f)
                lineTo(731f, 549f)
                lineTo(552f, 549f)
                lineTo(552f, 764f)
                quadTo(552f, 776.75f, 543.38f, 785.37f)
                quadTo(534.75f, 794f, 522f, 794f)
                lineTo(200f, 794f)
                close()
                moveTo(230f, 734f)
                lineTo(492f, 734f)
                lineTo(492f, 549f)
                lineTo(230f, 549f)
                lineTo(230f, 734f)
                close()
            }
        }.build()
        return _Store!!
    }

@Suppress("ObjectPropertyName")
private var _Store: ImageVector? = null
