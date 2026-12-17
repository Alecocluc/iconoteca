package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentFolder20: ImageVector
    get() {
        if (_DocumentFolder20 != null) {
            return _DocumentFolder20!!
        }
        _DocumentFolder20 = ImageVector.Builder(
            name = "DocumentFolder20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.27f)
                curveToRelative(0.6f, 0.34f, 1f, 0.99f, 1f, 1.73f)
                verticalLineToRelative(6.27f)
                curveToRelative(0.6f, 0.34f, 1f, 0.99f, 1f, 1.73f)
                verticalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -1.73f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveTo(5f, 7f)
                horizontalLineToRelative(1.88f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(4.12f, 4.12f)
                arcToRelative(1f, 1f, 0f, false, false, 0.59f, 0.28f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                close()
                moveTo(4f, 9f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1.88f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, -0.59f)
                lineTo(7.59f, 8.3f)
                arcTo(1f, 1f, 0f, false, false, 6.88f, 8f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _DocumentFolder20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder20: ImageVector? = null
