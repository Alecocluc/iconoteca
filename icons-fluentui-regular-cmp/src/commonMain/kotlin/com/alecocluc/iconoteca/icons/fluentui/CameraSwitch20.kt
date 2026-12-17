package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraSwitch20: ImageVector
    get() {
        if (_CameraSwitch20 != null) {
            return _CameraSwitch20!!
        }
        _CameraSwitch20 = ImageVector.Builder(
            name = "CameraSwitch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(11.3f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(16f, 15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(4.71f, 15f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-3f, -5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _CameraSwitch20!!
    }

@Suppress("ObjectPropertyName")
private var _CameraSwitch20: ImageVector? = null
