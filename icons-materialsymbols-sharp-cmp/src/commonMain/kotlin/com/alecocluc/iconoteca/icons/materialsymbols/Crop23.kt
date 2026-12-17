package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Crop23: ImageVector
    get() {
        if (_Crop23 != null) {
            return _Crop23!!
        }
        _Crop23 = ImageVector.Builder(
            name = "Crop23",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 880f)
                lineTo(240f, 80f)
                lineTo(720f, 80f)
                lineTo(720f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(300f, 820f)
                lineTo(660f, 820f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 820f)
                close()
                moveTo(300f, 820f)
                lineTo(300f, 140f)
                lineTo(300f, 820f)
                close()
            }
        }.build()
        return _Crop23!!
    }

@Suppress("ObjectPropertyName")
private var _Crop23: ImageVector? = null
