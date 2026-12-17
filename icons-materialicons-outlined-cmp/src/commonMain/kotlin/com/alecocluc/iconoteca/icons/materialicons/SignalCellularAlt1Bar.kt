package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellularAlt1Bar: ImageVector
    get() {
        if (_SignalCellularAlt1Bar != null) {
            return _SignalCellularAlt1Bar!!
        }
        _SignalCellularAlt1Bar = ImageVector.Builder(
            name = "SignalCellularAlt1Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 14f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _SignalCellularAlt1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAlt1Bar: ImageVector? = null
