package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentPy16: ImageVector
    get() {
        if (_DocumentPy16 != null) {
            return _DocumentPy16!!
        }
        _DocumentPy16 = ImageVector.Builder(
            name = "DocumentPy16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.65f, 1.44f)
                lineToRelative(2.91f, 2.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7.91f)
                curveToRelative(0.06f, -0.16f, 0.09f, -0.33f, 0.09f, -0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                horizontalLineTo(9.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                verticalLineTo(2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6.39f)
                lineToRelative(-0.07f, 0.06f)
                curveToRelative(-0.28f, -0.19f, -0.6f, -0.33f, -0.93f, -0.39f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.39f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                close()
                moveTo(9f, 4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.29f)
                lineTo(9f, 2.21f)
                verticalLineTo(4.5f)
                close()
                moveTo(1.5f, 10f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                horizontalLineTo(2f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(5f, 0.67f)
                lineToRelative(1.4f, -1.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.1f)
                lineToRelative(-1.1f, 1.47f)
                lineToRelative(-1.1f, -1.47f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.8f, 0.6f)
                lineTo(6f, 12.67f)
                verticalLineToRelative(1.83f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-1.83f)
                close()
            }
        }.build()
        return _DocumentPy16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPy16: ImageVector? = null
