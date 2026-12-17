package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentContract16: ImageVector
    get() {
        if (_DocumentContract16 != null) {
            return _DocumentContract16!!
        }
        _DocumentContract16 = ImageVector.Builder(
            name = "DocumentContract16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.2f, 10.5f)
                lineToRelative(0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-0.65f, 0.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.64f, 0.65f)
                lineToRelative(-0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.65f, -0.64f)
                lineToRelative(0.65f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                close()
                moveTo(3.6f, 1.59f)
                arcTo(2f, 2f, 0f, false, true, 5f, 1f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.4f, 0f, 0.77f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.91f, 2.91f)
                curveToRelative(0.28f, 0.29f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.41f)
                close()
                moveTo(12f, 11f)
                verticalLineTo(6f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                verticalLineTo(2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(12f)
                close()
                moveTo(9.5f, 5f)
                horizontalLineToRelative(2.3f)
                lineTo(9f, 2.2f)
                verticalLineToRelative(2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _DocumentContract16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentContract16: ImageVector? = null
