package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Book5: ImageVector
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
                lineTo(548f, 47f)
                quadTo(576f, 41f, 598f, 59.14f)
                quadTo(620f, 77.28f, 620f, 106f)
                lineTo(620f, 603f)
                quadTo(620f, 624.16f, 607f, 640.58f)
                quadTo(594f, 657f, 573f, 662f)
                lineTo(260f, 729f)
                quadTo(242.86f, 732.69f, 231.43f, 746.54f)
                quadTo(220f, 760.38f, 220f, 777f)
                quadTo(220f, 796f, 235f, 808f)
                quadTo(250f, 820f, 270f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 190f)
                quadTo(740f, 177.25f, 748.68f, 168.62f)
                quadTo(757.35f, 160f, 770.18f, 160f)
                quadTo(783f, 160f, 791.5f, 168.62f)
                quadTo(800f, 177.25f, 800f, 190f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(270f, 880f)
                close()
                moveTo(316.16f, 657.1f)
                quadTo(326.59f, 654.93f, 333.29f, 646.97f)
                quadTo(340f, 639f, 340f, 628f)
                lineTo(340f, 188f)
                quadTo(340f, 173.86f, 329f, 164.93f)
                quadTo(318f, 156f, 303.84f, 158.9f)
                quadTo(293.41f, 161.07f, 286.71f, 169.03f)
                quadTo(280f, 177f, 280f, 188f)
                lineTo(280f, 628f)
                quadTo(280f, 642.14f, 291f, 651.07f)
                quadTo(302f, 660f, 316.16f, 657.1f)
                close()
            }
        }.build()
        return _Book5!!
    }

@Suppress("ObjectPropertyName")
private var _Book5: ImageVector? = null
