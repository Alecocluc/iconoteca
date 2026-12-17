package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 60f)
                horizontalLineTo(178.13f)
                lineTo(163.32f, 37.78f)
                arcTo(4f, 4f, 0f, false, false, 160f, 36f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -3.32f, 1.78f)
                lineTo(77.85f, 60f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 80f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 208f, 60f)
                close()
                moveToRelative(12f, 132f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 48f, 68f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 3.33f, -1.78f)
                lineTo(98.13f, 44f)
                horizontalLineToRelative(59.72f)
                lineToRelative(14.82f, 22.22f)
                arcTo(4f, 4f, 0f, false, false, 176f, 68f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveTo(128f, 92f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 92f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null
