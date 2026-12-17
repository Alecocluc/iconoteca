package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FiberPin: ImageVector
    get() {
        if (_FiberPin != null) {
            return _FiberPin!!
        }
        _FiberPin = ImageVector.Builder(
            name = "FiberPin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 10.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -1.99f, 0.89f, -1.99f, 2f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.11f, 0.89f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.11f, 0f, 2f, -0.89f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                close()
                moveTo(9f, 11.5f)
                curveToRelative(0f, 0.85f, -0.65f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.85f, 0f, 1.5f, 0.65f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(3.5f, 3.5f)
                horizontalLineTo(11f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineToRelative(-1.2f)
                lineToRelative(-2.55f, -3.5f)
                verticalLineTo(15f)
                horizontalLineTo(15f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.25f)
                lineToRelative(2.5f, 3.5f)
                verticalLineTo(9f)
                horizontalLineTo(20f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _FiberPin!!
    }

@Suppress("ObjectPropertyName")
private var _FiberPin: ImageVector? = null
