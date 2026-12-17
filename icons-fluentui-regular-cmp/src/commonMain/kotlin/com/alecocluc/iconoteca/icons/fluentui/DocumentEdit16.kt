package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentEdit16: ImageVector
    get() {
        if (_DocumentEdit16 != null) {
            return _DocumentEdit16!!
        }
        _DocumentEdit16 = ImageVector.Builder(
            name = "DocumentEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.05f)
                lineToRelative(0.25f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.44f)
                curveToRelative(0.3f, -0.2f, 0.65f, -0.34f, 1f, -0.4f)
                verticalLineTo(5.4f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineTo(9.65f, 1.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.58f, 1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6.8f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.2f)
                lineTo(11.8f, 5f)
                close()
                moveTo(13f, 8.06f)
                curveToRelative(-0.24f, 0.07f, -0.47f, 0.2f, -0.66f, 0.4f)
                lineToRelative(-4.3f, 4.28f)
                curveToRelative(-0.34f, 0.35f, -0.59f, 0.78f, -0.71f, 1.26f)
                lineToRelative(-0.01f, 0.03f)
                lineToRelative(-0.3f, 1.21f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcTo(1.56f, 1.56f, 0f, false, false, 13f, 8.06f)
                close()
            }
        }.build()
        return _DocumentEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentEdit16: ImageVector? = null
