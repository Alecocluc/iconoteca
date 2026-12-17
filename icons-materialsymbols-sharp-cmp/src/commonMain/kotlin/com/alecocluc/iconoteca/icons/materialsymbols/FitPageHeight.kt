package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FitPageHeight: ImageVector
    get() {
        if (_FitPageHeight != null) {
            return _FitPageHeight!!
        }
        _FitPageHeight = ImageVector.Builder(
            name = "FitPageHeight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 336f)
                lineTo(576f, 336f)
                lineTo(480f, 240f)
                lineTo(384f, 336f)
                close()
                moveTo(480f, 720f)
                lineTo(576f, 624f)
                lineTo(384f, 624f)
                lineTo(480f, 720f)
                close()
                moveTo(800f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(740f, 140f)
                close()
            }
        }.build()
        return _FitPageHeight!!
    }

@Suppress("ObjectPropertyName")
private var _FitPageHeight: ImageVector? = null
