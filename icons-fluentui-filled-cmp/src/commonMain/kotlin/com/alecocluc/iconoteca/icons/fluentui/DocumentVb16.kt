package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentVb16: ImageVector
    get() {
        if (_DocumentVb16 != null) {
            return _DocumentVb16!!
        }
        _DocumentVb16 = ImageVector.Builder(
            name = "DocumentVb16",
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
                horizontalLineTo(8.75f)
                curveToRelative(0.14f, -0.19f, 0.26f, -0.4f, 0.35f, -0.63f)
                arcToRelative(2.56f, 2.56f, 0f, false, false, -0.21f, -2.16f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, -0.17f, -1.87f)
                arcTo(2.47f, 2.47f, 0f, false, false, 6.5f, 9f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.27f, 0f, -0.53f, 0.07f, -0.75f, 0.2f)
                arcTo(1.54f, 1.54f, 0f, false, false, 4f, 9f)
                verticalLineTo(2.5f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(-1f, 7.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.27f, 0.76f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.12f, 2.37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.86f, 0.27f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 11.6f)
                close()
                moveTo(6.5f, 11f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
                moveTo(6f, 14f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-3.03f, 0.67f)
                lineToRelative(1.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, -0.35f)
                lineTo(2.5f, 13.07f)
                lineToRelative(-1.03f, -2.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.93f, -0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.38f)
                lineToRelative(1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, 0.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.33f)
                close()
            }
        }.build()
        return _DocumentVb16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentVb16: ImageVector? = null
