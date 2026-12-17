package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ShopTwo: ImageVector
    get() {
        if (_ShopTwo != null) {
            return _ShopTwo!!
        }
        _ShopTwo = ImageVector.Builder(
            name = "ShopTwo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 600f)
                lineTo(650f, 471f)
                lineTo(450f, 342f)
                lineTo(450f, 600f)
                close()
                moveTo(40f, 880f)
                lineTo(40f, 361f)
                lineTo(100f, 361f)
                lineTo(100f, 820f)
                lineTo(709f, 820f)
                lineTo(709f, 880f)
                lineTo(40f, 880f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 182f)
                lineTo(402f, 182f)
                lineTo(402f, 40f)
                lineTo(678f, 40f)
                lineTo(678f, 182f)
                lineTo(920f, 182f)
                lineTo(920f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(462f, 182f)
                lineTo(618f, 182f)
                lineTo(618f, 100f)
                lineTo(462f, 100f)
                lineTo(462f, 182f)
                close()
                moveTo(220f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 242f)
                lineTo(220f, 242f)
                lineTo(220f, 700f)
                close()
                moveTo(220f, 242f)
                lineTo(220f, 700f)
                lineTo(220f, 242f)
                close()
            }
        }.build()
        return _ShopTwo!!
    }

@Suppress("ObjectPropertyName")
private var _ShopTwo: ImageVector? = null
