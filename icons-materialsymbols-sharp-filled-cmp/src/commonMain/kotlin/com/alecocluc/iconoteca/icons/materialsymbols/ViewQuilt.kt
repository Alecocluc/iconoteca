package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ViewQuilt: ImageVector
    get() {
        if (_ViewQuilt != null) {
            return _ViewQuilt!!
        }
        _ViewQuilt = ImageVector.Builder(
            name = "ViewQuilt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 465f)
                lineTo(370f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 465f)
                lineTo(370f, 465f)
                close()
                moveTo(620f, 760f)
                lineTo(620f, 495f)
                lineTo(840f, 495f)
                lineTo(840f, 760f)
                lineTo(620f, 760f)
                close()
                moveTo(370f, 760f)
                lineTo(370f, 495f)
                lineTo(590f, 495f)
                lineTo(590f, 760f)
                lineTo(370f, 760f)
                close()
                moveTo(120f, 760f)
                lineTo(120f, 200f)
                lineTo(340f, 200f)
                lineTo(340f, 760f)
                lineTo(120f, 760f)
                close()
            }
        }.build()
        return _ViewQuilt!!
    }

@Suppress("ObjectPropertyName")
private var _ViewQuilt: ImageVector? = null
