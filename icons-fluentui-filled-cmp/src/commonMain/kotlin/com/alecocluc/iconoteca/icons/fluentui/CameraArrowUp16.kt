package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraArrowUp16: ImageVector
    get() {
        if (_CameraArrowUp16 != null) {
            return _CameraArrowUp16!!
        }
        _CameraArrowUp16 = ImageVector.Builder(
            name = "CameraArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.34f, 1.12f)
                arcTo(5.52f, 5.52f, 0f, false, true, 14f, 6.6f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-0.7f)
                lineToRelative(-0.58f, -1.17f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.38f, 2f)
                horizontalLineTo(6.62f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineTo(4.69f, 4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.2f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.08f, -2.66f)
                arcTo(3f, 3f, 0f, false, true, 8f, 5f)
                close()
                moveToRelative(1.28f, 1.47f)
                arcToRelative(5.52f, 5.52f, 0f, false, false, -2.81f, 2.81f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, -2.82f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, -2.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(11f, 10.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.14f)
                close()
            }
        }.build()
        return _CameraArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _CameraArrowUp16: ImageVector? = null
