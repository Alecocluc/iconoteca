package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PriceChange: ImageVector
    get() {
        if (_PriceChange != null) {
            return _PriceChange!!
        }
        _PriceChange = ImageVector.Builder(
            name = "PriceChange",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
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
                moveTo(324f, 686f)
                lineTo(384f, 686f)
                lineTo(384f, 641f)
                lineTo(432f, 641f)
                quadTo(448f, 641f, 457.5f, 629f)
                quadTo(467f, 617f, 467f, 602f)
                lineTo(467f, 487.26f)
                quadTo(467f, 471f, 457.5f, 459.5f)
                quadTo(448f, 448f, 432f, 448f)
                lineTo(297f, 448f)
                lineTo(297f, 379f)
                lineTo(467f, 379f)
                lineTo(467f, 319f)
                lineTo(384f, 319f)
                lineTo(384f, 274f)
                lineTo(324f, 274f)
                lineTo(324f, 319f)
                lineTo(276f, 319f)
                quadTo(260f, 319f, 248.5f, 331f)
                quadTo(237f, 343f, 237f, 359.12f)
                lineTo(237f, 472.88f)
                quadTo(237f, 489f, 248.5f, 498.5f)
                quadTo(260f, 508f, 276f, 508f)
                lineTo(407f, 508f)
                lineTo(407f, 581f)
                lineTo(237f, 581f)
                lineTo(237f, 641f)
                lineTo(324f, 641f)
                lineTo(324f, 686f)
                close()
                moveTo(650f, 651f)
                lineTo(710f, 591f)
                lineTo(590f, 591f)
                lineTo(650f, 651f)
                close()
                moveTo(590f, 379f)
                lineTo(710f, 379f)
                lineTo(650f, 319f)
                lineTo(590f, 379f)
                close()
            }
        }.build()
        return _PriceChange!!
    }

@Suppress("ObjectPropertyName")
private var _PriceChange: ImageVector? = null
