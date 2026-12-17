package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Capture: ImageVector
    get() {
        if (_Capture != null) {
            return _Capture!!
        }
        _Capture = ImageVector.Builder(
            name = "Capture",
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
                moveTo(260f, 650f)
                lineTo(700f, 650f)
                quadTo(712.75f, 650f, 721.38f, 641.37f)
                quadTo(730f, 632.75f, 730f, 620f)
                lineTo(730f, 340f)
                quadTo(730f, 327.25f, 721.38f, 318.62f)
                quadTo(712.75f, 310f, 700f, 310f)
                lineTo(260f, 310f)
                quadTo(247.25f, 310f, 238.63f, 318.62f)
                quadTo(230f, 327.25f, 230f, 340f)
                lineTo(230f, 620f)
                quadTo(230f, 632.75f, 238.63f, 641.37f)
                quadTo(247.25f, 650f, 260f, 650f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Capture!!
    }

@Suppress("ObjectPropertyName")
private var _Capture: ImageVector? = null
