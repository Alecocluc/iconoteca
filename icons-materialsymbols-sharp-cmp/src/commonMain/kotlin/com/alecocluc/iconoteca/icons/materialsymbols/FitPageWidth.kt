package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FitPageWidth: ImageVector
    get() {
        if (_FitPageWidth != null) {
            return _FitPageWidth!!
        }
        _FitPageWidth = ImageVector.Builder(
            name = "FitPageWidth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(336f, 576f)
                lineTo(336f, 384f)
                lineTo(240f, 480f)
                lineTo(336f, 576f)
                close()
                moveTo(720f, 480f)
                lineTo(624f, 384f)
                lineTo(624f, 576f)
                lineTo(720f, 480f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
            }
        }.build()
        return _FitPageWidth!!
    }

@Suppress("ObjectPropertyName")
private var _FitPageWidth: ImageVector? = null
