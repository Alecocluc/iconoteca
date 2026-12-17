package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentPageTopLeft20: ImageVector
    get() {
        if (_DocumentPageTopLeft20 != null) {
            return _DocumentPageTopLeft20!!
        }
        _DocumentPageTopLeft20 = ImageVector.Builder(
            name = "DocumentPageTopLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.07f, 9.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.15f)
                lineTo(8.14f, 9f)
                horizontalLineToRelative(1.24f)
                lineToRelative(-0.07f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.15f)
                lineTo(10.4f, 9f)
                horizontalLineToRelative(0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.46f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineToRelative(0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.59f)
                lineToRelative(0.14f, -0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.14f)
                lineTo(9.9f, 5.5f)
                horizontalLineTo(8.66f)
                lineToRelative(0.14f, -0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.14f)
                lineTo(7.66f, 5.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                lineTo(7.28f, 8f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.64f)
                lineToRelative(-0.07f, 0.44f)
                close()
                moveTo(9.75f, 6.5f)
                lineTo(9.53f, 8f)
                horizontalLineTo(8.3f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineToRelative(1.24f)
                close()
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _DocumentPageTopLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPageTopLeft20: ImageVector? = null
