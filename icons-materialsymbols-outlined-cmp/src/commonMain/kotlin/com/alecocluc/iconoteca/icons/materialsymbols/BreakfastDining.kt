package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BreakfastDining: ImageVector
    get() {
        if (_BreakfastDining != null) {
            return _BreakfastDining!!
        }
        _BreakfastDining = ImageVector.Builder(
            name = "BreakfastDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 840f)
                quadTo(204f, 840f, 187f, 823f)
                quadTo(170f, 806f, 170f, 780f)
                lineTo(170f, 413f)
                quadTo(131f, 391f, 105.5f, 356.5f)
                quadTo(80f, 322f, 80f, 268f)
                quadTo(80f, 205f, 122.5f, 162.5f)
                quadTo(165f, 120f, 228f, 120f)
                lineTo(732f, 120f)
                quadTo(795f, 120f, 837.5f, 162.5f)
                quadTo(880f, 205f, 880f, 268f)
                quadTo(880f, 322f, 854.5f, 356.5f)
                quadTo(829f, 391f, 791f, 413f)
                lineTo(791f, 780f)
                quadTo(791f, 806f, 774f, 823f)
                quadTo(757f, 840f, 731f, 840f)
                lineTo(230f, 840f)
                close()
                moveTo(230f, 780f)
                lineTo(731f, 780f)
                lineTo(731f, 385f)
                lineTo(766f, 363f)
                quadTo(789f, 349f, 804.5f, 326f)
                quadTo(820f, 303f, 820f, 268f)
                quadTo(820f, 231f, 794.5f, 205.5f)
                quadTo(769f, 180f, 732f, 180f)
                lineTo(228f, 180f)
                quadTo(191f, 180f, 165.5f, 205.5f)
                quadTo(140f, 231f, 140f, 268f)
                quadTo(140f, 304f, 155f, 326.5f)
                quadTo(170f, 349f, 195f, 364f)
                lineTo(230f, 385f)
                lineTo(230f, 780f)
                close()
                moveTo(459f, 711f)
                quadTo(469f, 721f, 480.5f, 721f)
                quadTo(492f, 721f, 502f, 711f)
                lineTo(672f, 541f)
                quadTo(682f, 531f, 682f, 519.5f)
                quadTo(682f, 508f, 672f, 498f)
                lineTo(502f, 328f)
                quadTo(494f, 320f, 480.5f, 320f)
                quadTo(467f, 320f, 459f, 328f)
                lineTo(289f, 498f)
                quadTo(279f, 508f, 279f, 519.5f)
                quadTo(279f, 531f, 289f, 541f)
                lineTo(459f, 711f)
                close()
                moveTo(480f, 650f)
                lineTo(352f, 522f)
                lineTo(480f, 394f)
                lineTo(608f, 522f)
                lineTo(480f, 650f)
                close()
                moveTo(481f, 480f)
                close()
            }
        }.build()
        return _BreakfastDining!!
    }

@Suppress("ObjectPropertyName")
private var _BreakfastDining: ImageVector? = null
