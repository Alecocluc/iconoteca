package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentEdit20: ImageVector
    get() {
        if (_DocumentEdit20 != null) {
            return _DocumentEdit20!!
        }
        _DocumentEdit20 = ImageVector.Builder(
            name = "DocumentEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 8f)
                horizontalLineTo(16f)
                verticalLineToRelative(-0.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.06f, -0.4f)
                verticalLineTo(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.38f, -0.65f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.59f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.22f)
                lineToRelative(-0.01f, -0.03f)
                arcTo(1.86f, 1.86f, 0f, false, true, 8f, 17f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.2f)
                lineTo(14.8f, 7f)
                horizontalLineToRelative(-3.3f)
                close()
                moveToRelative(3.3f, 2.55f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.65f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                lineToRelative(4.83f, -4.83f)
                close()
            }
        }.build()
        return _DocumentEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentEdit20: ImageVector? = null
