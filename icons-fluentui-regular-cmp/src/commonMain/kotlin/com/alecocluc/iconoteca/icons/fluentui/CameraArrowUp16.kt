package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraArrowUp16: ImageVector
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
                moveTo(9.28f, 6.47f)
                curveToRelative(0.34f, -0.15f, 0.7f, -0.27f, 1.06f, -0.35f)
                arcToRelative(3f, 3f, 0f, true, false, -4.22f, 4.22f)
                curveToRelative(0.08f, -0.37f, 0.2f, -0.72f, 0.35f, -1.06f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, -2.82f)
                close()
                moveTo(13f, 6f)
                verticalLineToRelative(0.2f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.24f, 1f, 0.4f)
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
                curveToRelative(-0.08f, -0.32f, -0.15f, -0.66f, -0.18f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(0.72f, -1.44f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.62f, 3f)
                horizontalLineToRelative(2.76f)
                curveToRelative(0.2f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(0.72f, 1.44f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11f, 5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(3f, 5.5f)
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
