package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Car: ImageVector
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
                moveTo(240f, 116f)
                horizontalLineTo(226.6f)
                lineTo(197.77f, 51.13f)
                arcToRelative(12f, 12f, 0f, false, false, -11f, -7.13f)
                horizontalLineTo(69.2f)
                arcToRelative(12f, 12f, 0f, false, false, -11f, 7.13f)
                lineTo(29.4f, 116f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(28f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(188f)
                horizontalLineTo(180f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(124f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(65.54f, 54.38f)
                arcTo(4f, 4f, 0f, false, true, 69.2f, 52f)
                horizontalLineTo(186.8f)
                arcToRelative(4f, 4f, 0f, false, true, 3.66f, 2.38f)
                lineTo(217.84f, 116f)
                horizontalLineTo(38.16f)
                close()
                moveTo(68f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineTo(68f)
                close()
                moveToRelative(148f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 216f, 212f)
                close()
                moveToRelative(4f, -32f)
                horizontalLineTo(36f)
                verticalLineTo(124f)
                horizontalLineTo(220f)
                close()
                moveTo(60f, 152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(64f)
                arcTo(4f, 4f, 0f, false, true, 60f, 152f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(176f)
                arcTo(4f, 4f, 0f, false, true, 172f, 152f)
                close()
            }
        }.build()
        return _Car!!
    }

@Suppress("ObjectPropertyName")
private var _Car: ImageVector? = null
