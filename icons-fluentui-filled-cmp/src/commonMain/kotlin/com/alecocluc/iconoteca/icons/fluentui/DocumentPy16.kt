package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPy16: ImageVector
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
                moveTo(10f, 4.5f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-1f, 0f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(7.91f)
                curveToRelative(0.06f, -0.16f, 0.09f, -0.32f, 0.09f, -0.5f)
                verticalLineTo(13f)
                lineToRelative(1.2f, -1.6f)
                curveToRelative(0.24f, -0.31f, 0.34f, -0.72f, 0.28f, -1.11f)
                curveToRelative(-0.05f, -0.4f, -0.26f, -0.75f, -0.58f, -0.99f)
                curveToRelative(-0.25f, -0.19f, -0.58f, -0.3f, -0.9f, -0.3f)
                horizontalLineToRelative(-0.15f)
                lineToRelative(-0.07f, 0.02f)
                curveToRelative(-0.39f, 0.05f, -0.74f, 0.26f, -0.98f, 0.58f)
                lineToRelative(-0.3f, 0.4f)
                lineToRelative(-0.3f, -0.4f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, -0.99f, -0.59f)
                lineTo(5.07f, 9f)
                horizontalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1f, 0.39f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(3.5f)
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
