package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SignalCellularAlt: ImageVector
    get() {
        if (_SignalCellularAlt != null) {
            return _SignalCellularAlt!!
        }
        _SignalCellularAlt = ImageVector.Builder(
            name = "SignalCellularAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                close()
                moveTo(5f, 14f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(6f, -5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _SignalCellularAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAlt: ImageVector? = null
