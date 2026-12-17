package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 760f)
                lineTo(200f, 700f)
                lineTo(760f, 700f)
                lineTo(760f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(209f, 608f)
                lineTo(480f, 200f)
                lineTo(751f, 608f)
                lineTo(209f, 608f)
                close()
                moveTo(481f, 548f)
                close()
                moveTo(319f, 548f)
                lineTo(641f, 548f)
                lineTo(480f, 310f)
                lineTo(319f, 548f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
