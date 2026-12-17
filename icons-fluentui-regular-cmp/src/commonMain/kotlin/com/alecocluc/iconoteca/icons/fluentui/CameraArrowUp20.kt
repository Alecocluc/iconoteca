package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraArrowUp20: ImageVector
    get() {
        if (_CameraArrowUp20 != null) {
            return _CameraArrowUp20!!
        }
        _CameraArrowUp20 = ImageVector.Builder(
            name = "CameraArrowUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(4f, 4f, 0f, false, false, -0.97f, 7.88f)
                curveToRelative(0.04f, -0.33f, 0.11f, -0.66f, 0.2f, -0.98f)
                arcToRelative(3f, 3f, 0f, true, true, 3.67f, -3.66f)
                curveToRelative(0.32f, -0.1f, 0.64f, -0.17f, 0.98f, -0.2f)
                arcTo(4f, 4f, 0f, false, false, 10f, 6f)
                close()
                moveTo(4.5f, 16f)
                horizontalLineToRelative(4.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(1.7f)
                lineToRelative(0.58f, -1.17f)
                curveToRelative(0.26f, -0.51f, 0.78f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(3.77f)
                curveToRelative(0.57f, 0f, 1.08f, 0.32f, 1.34f, 0.83f)
                lineTo(13.8f, 4f)
                horizontalLineToRelative(1.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(3.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, -0.68f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.28f)
                lineToRelative(-0.73f, -1.44f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11.9f, 3f)
                horizontalLineTo(8.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.28f)
                lineToRelative(-0.73f, 1.44f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(-2f)
                curveTo(3.68f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.83f, 0.68f, 1.5f, 1.5f, 1.5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, -2.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(14f, 13.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.14f)
                close()
            }
        }.build()
        return _CameraArrowUp20!!
    }

@Suppress("ObjectPropertyName")
private var _CameraArrowUp20: ImageVector? = null
