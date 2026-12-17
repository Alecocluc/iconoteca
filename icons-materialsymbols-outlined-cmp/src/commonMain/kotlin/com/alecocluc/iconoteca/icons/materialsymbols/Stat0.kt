package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Stat0: ImageVector
    get() {
        if (_Stat0 != null) {
            return _Stat0!!
        }
        _Stat0 = ImageVector.Builder(
            name = "Stat0",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 760f)
                lineTo(200f, 480f)
                lineTo(480f, 200f)
                lineTo(760f, 480f)
                lineTo(480f, 760f)
                close()
                moveTo(480f, 679f)
                lineTo(679f, 480f)
                lineTo(480f, 281f)
                lineTo(281f, 480f)
                lineTo(480f, 679f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Stat0!!
    }

@Suppress("ObjectPropertyName")
private var _Stat0: ImageVector? = null
