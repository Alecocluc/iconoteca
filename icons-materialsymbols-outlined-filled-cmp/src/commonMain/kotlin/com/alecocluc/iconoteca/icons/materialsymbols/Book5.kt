package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Book5: ImageVector
    get() {
        if (_Book5 != null) {
            return _Book5!!
        }
        _Book5 = ImageVector.Builder(
            name = "Book5",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 880f)
                quadTo(225f, 880f, 192.5f, 850.5f)
                quadTo(160f, 821f, 160f, 777f)
                lineTo(160f, 213f)
                quadTo(160f, 176f, 182f, 147.5f)
                quadTo(204f, 119f, 240f, 111f)
                lineTo(620f, 32f)
                lineTo(620f, 652f)
                lineTo(260f, 729f)
                quadTo(243f, 733f, 231.5f, 746.5f)
                quadTo(220f, 760f, 220f, 777f)
                quadTo(220f, 796f, 235f, 808f)
                quadTo(250f, 820f, 270f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 880f)
                lineTo(270f, 880f)
                close()
                moveTo(280f, 665f)
                lineTo(340f, 652f)
                lineTo(340f, 151f)
                lineTo(280f, 164f)
                lineTo(280f, 665f)
                close()
            }
        }.build()
        return _Book5!!
    }

@Suppress("ObjectPropertyName")
private var _Book5: ImageVector? = null
