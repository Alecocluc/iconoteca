package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VideoStable: ImageVector
    get() {
        if (_VideoStable != null) {
            return _VideoStable!!
        }
        _VideoStable = ImageVector.Builder(
            name = "VideoStable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(699f, 710f)
                lineTo(782f, 395f)
                quadTo(785f, 383f, 779f, 372f)
                quadTo(773f, 361f, 761f, 358f)
                lineTo(299f, 228f)
                quadTo(287f, 224f, 276f, 231f)
                quadTo(265f, 238f, 262f, 250f)
                lineTo(179f, 565f)
                quadTo(176f, 577f, 182f, 588f)
                quadTo(188f, 599f, 200f, 602f)
                lineTo(662f, 732f)
                quadTo(674f, 736f, 685f, 729f)
                quadTo(696f, 722f, 699f, 710f)
                close()
                moveTo(648f, 666f)
                lineTo(245f, 552f)
                lineTo(313f, 294f)
                lineTo(716f, 408f)
                lineTo(648f, 666f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _VideoStable!!
    }

@Suppress("ObjectPropertyName")
private var _VideoStable: ImageVector? = null
