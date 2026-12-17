package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Uppercase: ImageVector
    get() {
        if (_Uppercase != null) {
            return _Uppercase!!
        }
        _Uppercase = ImageVector.Builder(
            name = "Uppercase",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(674f, 720f)
                lineTo(674f, 434f)
                lineTo(600f, 508f)
                lineTo(558f, 466f)
                lineTo(704f, 320f)
                lineTo(850f, 466f)
                lineTo(808f, 508f)
                lineTo(734f, 434f)
                lineTo(734f, 720f)
                lineTo(674f, 720f)
                close()
                moveTo(160f, 720f)
                lineTo(321f, 280f)
                lineTo(374f, 280f)
                lineTo(536f, 720f)
                lineTo(484f, 720f)
                lineTo(441f, 599f)
                lineTo(254f, 599f)
                lineTo(211f, 720f)
                lineTo(160f, 720f)
                close()
                moveTo(270f, 555f)
                lineTo(425f, 555f)
                lineTo(348f, 338f)
                lineTo(346f, 338f)
                lineTo(270f, 555f)
                close()
            }
        }.build()
        return _Uppercase!!
    }

@Suppress("ObjectPropertyName")
private var _Uppercase: ImageVector? = null
