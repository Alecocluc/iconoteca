package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Save16: ImageVector
    get() {
        if (_Save16 != null) {
            return _Save16!!
        }
        _Save16 = ImageVector.Builder(
            name = "Save16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                verticalLineTo(9.5f)
                curveTo(4f, 8.67f, 4.67f, 8f, 5.5f, 8f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, -0.7f)
                lineTo(11.1f, 3.28f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, -0.29f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                curveTo(10f, 5.33f, 9.33f, 6f, 8.5f, 6f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 4.5f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2f, 0f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5f, 10f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(6f)
                close()
                moveTo(2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.38f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(1.62f, 1.62f)
                arcTo(2f, 2f, 0f, false, true, 14f, 5.62f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _Save16!!
    }

@Suppress("ObjectPropertyName")
private var _Save16: ImageVector? = null
