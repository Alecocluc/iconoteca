package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gas16: ImageVector
    get() {
        if (_Gas16 != null) {
            return _Gas16!!
        }
        _Gas16 = ImageVector.Builder(
            name = "Gas16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.77f)
                curveToRelative(0.6f, 0.35f, 1f, 0.99f, 1f, 1.73f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineToRelative(0.73f)
                lineToRelative(1.85f, -2.78f)
                lineToRelative(0.04f, -0.05f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10f, 1f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(4.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(8.71f, 9f)
                lineToRelative(1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(8f, 9.71f)
                lineToRelative(-1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(7.29f, 9f)
                lineTo(5.65f, 7.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(8f, 8.29f)
                lineToRelative(1.65f, -1.64f)
                close()
                moveTo(8.93f, 4f)
                horizontalLineTo(11f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.73f)
                lineTo(8.93f, 4f)
                close()
            }
        }.build()
        return _Gas16!!
    }

@Suppress("ObjectPropertyName")
private var _Gas16: ImageVector? = null
