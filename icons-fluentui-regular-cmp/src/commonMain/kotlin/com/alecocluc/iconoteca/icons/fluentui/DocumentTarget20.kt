package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentTarget20: ImageVector
    get() {
        if (_DocumentTarget20 != null) {
            return _DocumentTarget20!!
        }
        _DocumentTarget20 = ImageVector.Builder(
            name = "DocumentTarget20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6.26f)
                lineToRelative(0.02f, -0.01f)
                curveToRelative(0.1f, -0.54f, 0.47f, -0.99f, 0.98f, -1.16f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.24f)
                curveToRelative(-0.25f, 0.38f, -0.56f, 0.71f, -0.91f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.59f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.8f, 5f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.2f)
                lineTo(14.8f, 7f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2.04f, 14f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 17.96f)
                verticalLineToRelative(0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.96f, 15f)
                horizontalLineToRelative(0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 11.04f)
                verticalLineToRelative(-0.54f)
                close()
                moveToRelative(2f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _DocumentTarget20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTarget20: ImageVector? = null
