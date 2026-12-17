package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Book5: ImageVector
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
                quadTo(225f, 880f, 192.5f, 850.36f)
                quadTo(160f, 820.73f, 160f, 777f)
                lineTo(160f, 213f)
                quadTo(160f, 176.43f, 182.12f, 147.57f)
                quadTo(204.24f, 118.7f, 240f, 111f)
                lineTo(620f, 32f)
                lineTo(620f, 652f)
                lineTo(260f, 729f)
                quadTo(242.86f, 732.69f, 231.43f, 746.54f)
                quadTo(220f, 760.38f, 220f, 777f)
                quadTo(220f, 796f, 235f, 808f)
                quadTo(250f, 820f, 270f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 880f)
                lineTo(270f, 880f)
                close()
                moveTo(340f, 652f)
                lineTo(560f, 605f)
                lineTo(560f, 106f)
                lineTo(340f, 151f)
                lineTo(340f, 652f)
                close()
                moveTo(280f, 664.81f)
                lineTo(280f, 164f)
                lineTo(260f, 168f)
                quadTo(243f, 172f, 231.5f, 183.83f)
                quadTo(220f, 195.65f, 220f, 213f)
                lineTo(220f, 684f)
                quadTo(229.06f, 678.8f, 239.03f, 674.9f)
                quadTo(249f, 671f, 260f, 669f)
                lineTo(280f, 664.81f)
                close()
                moveTo(220f, 173f)
                lineTo(220f, 684f)
                lineTo(220f, 173f)
                close()
            }
        }.build()
        return _Book5!!
    }

@Suppress("ObjectPropertyName")
private var _Book5: ImageVector? = null
