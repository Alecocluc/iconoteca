package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellularOff: ImageVector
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
                lineToRelative(-8.31f, 8.31f)
                lineToRelative(8.31f, 8.3f)
                close()
                moveTo(4.91f, 4.36f)
                lineTo(3.5f, 5.77f)
                lineToRelative(6.36f, 6.37f)
                lineTo(1f, 21f)
                horizontalLineToRelative(17.73f)
                lineToRelative(2f, 2f)
                lineToRelative(1.41f, -1.41f)
                close()
            }
        }.build()
        return _SignalCellularOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularOff: ImageVector? = null
