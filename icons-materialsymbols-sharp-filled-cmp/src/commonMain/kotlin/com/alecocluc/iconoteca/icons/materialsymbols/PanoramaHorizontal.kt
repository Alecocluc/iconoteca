package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PanoramaHorizontal: ImageVector
    get() {
        if (_PanoramaHorizontal != null) {
            return _PanoramaHorizontal!!
        }
        _PanoramaHorizontal = ImageVector.Builder(
            name = "PanoramaHorizontal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 820f)
                lineTo(80f, 140f)
                quadTo(127f, 163f, 235f, 191.5f)
                quadTo(343f, 220f, 480f, 220f)
                quadTo(617f, 220f, 725f, 191.5f)
                quadTo(833f, 163f, 880f, 140f)
                lineTo(880f, 820f)
                quadTo(833f, 797f, 725f, 768.5f)
                quadTo(617f, 740f, 480f, 740f)
                quadTo(343f, 740f, 235f, 768.5f)
                quadTo(127f, 797f, 80f, 820f)
                close()
            }
        }.build()
        return _PanoramaHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaHorizontal: ImageVector? = null
