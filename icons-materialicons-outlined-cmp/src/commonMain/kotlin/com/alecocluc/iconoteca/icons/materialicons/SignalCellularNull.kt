package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellularNull: ImageVector
    get() {
        if (_SignalCellularNull != null) {
            return _SignalCellularNull!!
        }
        _SignalCellularNull = ImageVector.Builder(
            name = "SignalCellularNull",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 6.83f)
                verticalLineTo(20f)
                horizontalLineTo(6.83f)
                lineTo(20f, 6.83f)
                moveTo(22f, 2f)
                lineTo(2f, 22f)
                horizontalLineToRelative(20f)
                verticalLineTo(2f)
                close()
            }
        }.build()
        return _SignalCellularNull!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularNull: ImageVector? = null
