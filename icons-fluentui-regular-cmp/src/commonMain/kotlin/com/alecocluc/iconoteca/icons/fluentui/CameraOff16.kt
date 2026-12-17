package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraOff16: ImageVector
    get() {
        if (_CameraOff16 != null) {
            return _CameraOff16!!
        }
        _CameraOff16 = ImageVector.Builder(
            name = "CameraOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.15f, 14.85f)
                curveToRelative(0.1f, 0.1f, 0.22f, 0.15f, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.85f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(3.39f, 4.1f)
                arcTo(2f, 2f, 0f, false, false, 2f, 6f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.11f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                lineToRelative(0.27f, -0.01f)
                lineToRelative(1.88f, 1.87f)
                close()
                moveTo(11.29f, 12f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.3f)
                lineToRelative(1.25f, 1.26f)
                arcToRelative(3f, 3f, 0f, false, false, 4.18f, 4.18f)
                lineTo(11.3f, 12f)
                close()
                moveTo(6.28f, 6.98f)
                lineToRelative(2.74f, 2.74f)
                arcToRelative(2f, 2f, 0f, false, true, -2.74f, -2.74f)
                close()
                moveTo(12f, 4f)
                horizontalLineToRelative(-0.7f)
                lineToRelative(-0.58f, -1.17f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.38f, 2f)
                horizontalLineTo(6.62f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineToRelative(-0.11f, 0.22f)
                lineToRelative(0.74f, 0.74f)
                lineToRelative(0.26f, -0.51f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.62f, 3f)
                horizontalLineToRelative(2.76f)
                curveToRelative(0.2f, 0f, 0.37f, 0.1f, 0.45f, 0.28f)
                lineToRelative(0.72f, 1.44f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11f, 5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.88f)
                lineToRelative(0.86f, 0.85f)
                arcTo(2f, 2f, 0f, false, false, 14f, 11f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveTo(10.9f, 8.77f)
                arcTo(3f, 3f, 0f, false, false, 7.23f, 5.1f)
                lineToRelative(0.9f, 0.9f)
                curveToRelative(1f, 0.07f, 1.79f, 0.86f, 1.86f, 1.85f)
                lineToRelative(0.9f, 0.9f)
                close()
            }
        }.build()
        return _CameraOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOff16: ImageVector? = null
