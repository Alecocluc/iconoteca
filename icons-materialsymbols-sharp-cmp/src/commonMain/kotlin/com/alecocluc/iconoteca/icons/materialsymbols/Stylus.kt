package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Stylus: ImageVector
    get() {
        if (_Stylus != null) {
            return _Stylus!!
        }
        _Stylus = ImageVector.Builder(
            name = "Stylus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(358f, 800f)
                lineTo(108f, 852f)
                lineTo(160f, 602f)
                lineTo(358f, 800f)
                close()
                moveTo(358f, 800f)
                lineTo(160f, 602f)
                lineTo(675f, 87f)
                lineTo(873f, 285f)
                lineTo(358f, 800f)
                close()
                moveTo(346f, 727f)
                lineTo(788f, 285f)
                lineTo(675f, 172f)
                lineTo(233f, 614f)
                lineTo(346f, 727f)
                close()
            }
        }.build()
        return _Stylus!!
    }

@Suppress("ObjectPropertyName")
private var _Stylus: ImageVector? = null
