package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PinDrop: ImageVector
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
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 20f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(7f, -13f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                close()
                moveToRelative(0f, -5f)
                curveToRelative(3.27f, 0f, 7f, 2.46f, 7f, 7.15f)
                curveToRelative(0f, 3.12f, -2.33f, 6.41f, -7f, 9.85f)
                curveToRelative(-4.67f, -3.44f, -7f, -6.73f, -7f, -9.85f)
                curveTo(5f, 4.46f, 8.73f, 2f, 12f, 2f)
                close()
            }
        }.build()
        return _PinDrop!!
    }

@Suppress("ObjectPropertyName")
private var _PinDrop: ImageVector? = null
