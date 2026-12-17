package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PinDrop: ImageVector
    get() {
        if (_PinDrop != null) {
            return _PinDrop!!
        }
        _PinDrop = ImageVector.Builder(
            name = "PinDrop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                reflectiveCurveTo(6f, 4.69f, 6f, 8f)
                curveToRelative(0f, 4.5f, 6f, 11f, 6f, 11f)
                reflectiveCurveToRelative(6f, -6.5f, 6f, -11f)
                close()
                moveToRelative(-8f, 0f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                close()
                moveTo(5f, 20f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _PinDrop!!
    }

@Suppress("ObjectPropertyName")
private var _PinDrop: ImageVector? = null
