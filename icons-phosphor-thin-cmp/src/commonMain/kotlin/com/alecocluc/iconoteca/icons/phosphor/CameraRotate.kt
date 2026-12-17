package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CameraRotate: ImageVector
    get() {
        if (_CameraRotate != null) {
            return _CameraRotate!!
        }
        _CameraRotate = ImageVector.Builder(
            name = "CameraRotate",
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
                moveTo(172f, 96f)
                verticalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(14.66f)
                lineToRelative(-5.27f, -5.52f)
                arcToRelative(36.12f, 36.12f, 0f, false, false, -47f, -3.29f)
                arcToRelative(4f, 4f, 0f, true, true, -4.8f, -6.39f)
                arcToRelative(44.17f, 44.17f, 0f, false, true, 57.51f, 4.09f)
                lineTo(164f, 110f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-16.8f, 61.6f)
                arcToRelative(4f, 4f, 0f, false, true, -0.8f, 5.6f)
                arcToRelative(44.15f, 44.15f, 0f, false, true, -57.51f, -4.09f)
                lineTo(92f, 154f)
                verticalLineToRelative(14f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(97.34f)
                lineToRelative(5.27f, 5.52f)
                arcToRelative(36.12f, 36.12f, 0f, false, false, 47f, 3.29f)
                arcTo(4f, 4f, 0f, false, true, 155.2f, 157.6f)
                close()
            }
        }.build()
        return _CameraRotate!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRotate: ImageVector? = null
