package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenSync16: ImageVector
    get() {
        if (_PenSync16 != null) {
            return _PenSync16!!
        }
        _PenSync16 = ImageVector.Builder(
            name = "PenSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.73f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.71f, 2.7f)
                lineToRelative(-0.84f, 0.85f)
                arcTo(5.53f, 5.53f, 0f, false, false, 5f, 10.5f)
                curveToRelative(0f, 0.38f, 0.04f, 0.74f, 0.11f, 1.1f)
                lineToRelative(-0.06f, 0.06f)
                curveToRelative(-0.19f, 0.18f, -0.4f, 0.32f, -0.65f, 0.4f)
                lineToRelative(-2.74f, 0.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.91f, -2.74f)
                curveToRelative(0.08f, -0.24f, 0.22f, -0.46f, 0.4f, -0.65f)
                lineToRelative(7.4f, -7.39f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -1.72f, -0.1f)
                arcToRelative(2f, 2f, 0f, false, false, -0.66f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcTo(3f, 3f, 0f, false, true, 12f, 8.15f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.88f, 5.53f)
                arcTo(3f, 3f, 0f, false, true, 9f, 12.85f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 2.38f, -0.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.66f)
                close()
            }
        }.build()
        return _PenSync16!!
    }

@Suppress("ObjectPropertyName")
private var _PenSync16: ImageVector? = null
