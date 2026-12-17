package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Car: ImageVector
    get() {
        if (_Car != null) {
            return _Car!!
        }
        _Car = ImageVector.Builder(
            name = "Car",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 108f)
                horizontalLineToRelative(-8.2f)
                lineTo(205.08f, 47.88f)
                arcTo(20f, 20f, 0f, false, false, 186.8f, 36f)
                horizontalLineTo(69.2f)
                arcTo(20f, 20f, 0f, false, false, 50.92f, 47.88f)
                lineTo(24.2f, 108f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(188f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(132f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(71.8f, 60f)
                horizontalLineTo(184.2f)
                lineToRelative(21.33f, 48f)
                horizontalLineTo(50.47f)
                close()
                moveTo(60f, 204f)
                horizontalLineTo(44f)
                verticalLineTo(188f)
                horizontalLineTo(60f)
                close()
                moveToRelative(136f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(16f, -40f)
                horizontalLineTo(44f)
                verticalLineTo(132f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _Car!!
    }

@Suppress("ObjectPropertyName")
private var _Car: ImageVector? = null
