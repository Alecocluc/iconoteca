package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlbumAdd20: ImageVector
    get() {
        if (_AlbumAdd20 != null) {
            return _AlbumAdd20!!
        }
        _AlbumAdd20 = ImageVector.Builder(
            name = "AlbumAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5.6f)
                curveToRelative(0.16f, -0.32f, 0.3f, -0.65f, 0.4f, -1f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.6f)
                curveToRelative(-0.36f, 0.18f, -0.7f, 0.4f, -1f, 0.66f)
                verticalLineTo(6f)
                close()
                moveToRelative(11.5f, 5f)
                horizontalLineToRelative(-3.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.66f, -1f)
                horizontalLineToRelative(3.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineToRelative(-0.1f)
                curveTo(8f, 7.67f, 8.67f, 7f, 9.5f, 7f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveTo(10f, 13.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(13f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _AlbumAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _AlbumAdd20: ImageVector? = null
