package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentPageTopRight20: ImageVector
    get() {
        if (_DocumentPageTopRight20 != null) {
            return _DocumentPageTopRight20!!
        }
        _DocumentPageTopRight20 = ImageVector.Builder(
            name = "DocumentPageTopRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.07f, 9.44f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.15f)
                lineToRelative(0.08f, -0.59f)
                horizontalLineToRelative(1.24f)
                lineToRelative(-0.07f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.15f)
                lineTo(12.4f, 9f)
                horizontalLineToRelative(0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.46f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineToRelative(0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.59f)
                lineToRelative(0.14f, -0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.14f)
                lineTo(11.9f, 5.5f)
                horizontalLineToRelative(-1.24f)
                lineToRelative(0.14f, -0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.14f)
                lineTo(9.66f, 5.5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                lineTo(9.28f, 8f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.64f)
                lineToRelative(-0.07f, 0.44f)
                close()
                moveToRelative(2.68f, -2.94f)
                lineTo(11.53f, 8f)
                horizontalLineTo(10.3f)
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
        return _DocumentPageTopRight20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPageTopRight20: ImageVector? = null
