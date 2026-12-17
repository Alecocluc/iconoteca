package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SignalCellularOff: ImageVector
    get() {
        if (_SignalCellularOff != null) {
            return _SignalCellularOff!!
        }
        _SignalCellularOff = ImageVector.Builder(
            name = "SignalCellularOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 1f)
                lineToRelative(-8.59f, 8.59f)
                lineTo(21f, 18.18f)
                verticalLineTo(1f)
                close()
                moveTo(4.77f, 4.5f)
                lineTo(3.5f, 5.77f)
                lineToRelative(6.36f, 6.36f)
                lineTo(1f, 21f)
                horizontalLineToRelative(17.73f)
                lineToRelative(2f, 2f)
                lineTo(22f, 21.73f)
                lineTo(4.77f, 4.5f)
                close()
            }
        }.build()
        return _SignalCellularOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularOff: ImageVector? = null
