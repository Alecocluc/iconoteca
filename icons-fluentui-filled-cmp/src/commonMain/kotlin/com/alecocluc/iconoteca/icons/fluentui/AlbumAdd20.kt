package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlbumAdd20: ImageVector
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
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.26f)
                arcTo(5.49f, 5.49f, 0f, false, true, 4f, 8.2f)
                verticalLineTo(4f)
                close()
                moveToRelative(12f, 12f)
                horizontalLineToRelative(-5.6f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(3.1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                curveTo(8.67f, 7f, 8f, 7.67f, 8f, 8.5f)
                verticalLineToRelative(0.1f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -3f, -0.58f)
                verticalLineTo(4f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveToRelative(-2.5f, -6f)
                horizontalLineTo(9.74f)
                arcTo(5.53f, 5.53f, 0f, false, false, 9f, 9.26f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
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
