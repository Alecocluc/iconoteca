package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraOff16: ImageVector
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
                moveToRelative(1.85f, 1.15f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.89f, -1.88f)
                arcTo(3.98f, 3.98f, 0f, false, false, 12f, 13f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, 1.4f, -1.9f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                close()
                moveTo(5f, 8f)
                arcToRelative(3f, 3f, 0f, false, false, 4.73f, 2.44f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(2f, 2f, 0f, false, true, -2.73f, -2.73f)
                lineToRelative(-0.72f, -0.72f)
                arcTo(2.98f, 2.98f, 0f, false, false, 5f, 8f)
                close()
                moveToRelative(3f, -3f)
                arcToRelative(3f, 3f, 0f, false, true, 2.89f, 3.77f)
                lineToRelative(2.97f, 2.96f)
                arcTo(2f, 2f, 0f, false, false, 14f, 11f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-0.7f)
                lineToRelative(-0.58f, -1.17f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.38f, 2f)
                horizontalLineTo(6.62f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineToRelative(-0.11f, 0.22f)
                lineTo(7.23f, 5.1f)
                curveToRelative(0.25f, -0.06f, 0.5f, -0.11f, 0.77f, -0.11f)
                close()
                moveToRelative(1.99f, 2.86f)
                curveToRelative(-0.07f, -1f, -0.86f, -1.78f, -1.85f, -1.85f)
                lineToRelative(1.85f, 1.85f)
                close()
            }
        }.build()
        return _CameraOff16!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOff16: ImageVector? = null
