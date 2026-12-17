package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PanoramaVertical: ImageVector
    get() {
        if (_PanoramaVertical != null) {
            return _PanoramaVertical!!
        }
        _PanoramaVertical = ImageVector.Builder(
            name = "PanoramaVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 879f)
                quadTo(163f, 832f, 191.5f, 724f)
                quadTo(220f, 616f, 220f, 479f)
                quadTo(220f, 342f, 191.5f, 234f)
                quadTo(163f, 126f, 140f, 79f)
                lineTo(820f, 79f)
                quadTo(797f, 126f, 768.5f, 234f)
                quadTo(740f, 342f, 740f, 479f)
                quadTo(740f, 616f, 768.5f, 724f)
                quadTo(797f, 832f, 820f, 879f)
                lineTo(140f, 879f)
                close()
            }
        }.build()
        return _PanoramaVertical!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaVertical: ImageVector? = null
