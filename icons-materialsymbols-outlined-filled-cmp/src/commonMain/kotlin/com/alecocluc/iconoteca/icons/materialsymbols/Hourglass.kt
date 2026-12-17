package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Hourglass: ImageVector
    get() {
        if (_Hourglass != null) {
            return _Hourglass!!
        }
        _Hourglass = ImageVector.Builder(
            name = "Hourglass",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 820f)
                lineTo(248f, 820f)
                lineTo(248f, 693f)
                quadTo(248f, 622f, 288f, 564f)
                quadTo(328f, 506f, 394f, 480f)
                quadTo(328f, 453f, 288f, 395f)
                quadTo(248f, 337f, 248f, 266f)
                lineTo(248f, 140f)
                lineTo(160f, 140f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 140f)
                lineTo(712f, 140f)
                lineTo(712f, 266f)
                quadTo(712f, 337f, 672f, 395f)
                quadTo(632f, 453f, 566f, 480f)
                quadTo(632f, 506f, 672f, 564f)
                quadTo(712f, 622f, 712f, 693f)
                lineTo(712f, 820f)
                lineTo(800f, 820f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
            }
        }.build()
        return _Hourglass!!
    }

@Suppress("ObjectPropertyName")
private var _Hourglass: ImageVector? = null
