package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Premium32: ImageVector
    get() {
        if (_Premium32 != null) {
            return _Premium32!!
        }
        _Premium32 = ImageVector.Builder(
            name = "Premium32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4f)
                curveToRelative(-0.48f, 0f, -0.92f, 0.27f, -1.13f, 0.7f)
                lineToRelative(-3.75f, 7.76f)
                curveToRelative(-0.2f, 0.43f, -0.15f, 0.95f, 0.16f, 1.33f)
                lineToRelative(12.75f, 15.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.94f, 0f)
                lineToRelative(12.75f, -15.75f)
                curveToRelative(0.3f, -0.38f, 0.37f, -0.9f, 0.16f, -1.33f)
                lineTo(26.13f, 4.7f)
                curveTo(25.92f, 4.27f, 25.48f, 4f, 25f, 4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(-1.64f, 7.5f)
                lineToRelative(2.42f, -5f)
                horizontalLineToRelative(3.7f)
                lineToRelative(-1.57f, 5f)
                horizontalLineTo(5.36f)
                close()
                moveToRelative(0.3f, 2.5f)
                horizontalLineToRelative(4.1f)
                lineToRelative(2.87f, 8.6f)
                lineTo(5.67f, 14f)
                close()
                moveToRelative(6.74f, 0f)
                horizontalLineToRelative(7.2f)
                lineTo(16f, 24.8f)
                lineTo(12.4f, 14f)
                close()
                moveToRelative(9.83f, 0f)
                horizontalLineToRelative(4.1f)
                lineToRelative(-6.96f, 8.6f)
                lineToRelative(2.86f, -8.6f)
                close()
                moveToRelative(4.4f, -2.5f)
                horizontalLineTo(22.1f)
                lineToRelative(-1.56f, -5f)
                horizontalLineToRelative(3.69f)
                lineToRelative(2.42f, 5f)
                close()
                moveToRelative(-7.16f, 0f)
                horizontalLineToRelative(-6.94f)
                lineToRelative(1.56f, -5f)
                horizontalLineToRelative(3.82f)
                lineToRelative(1.56f, 5f)
                close()
            }
        }.build()
        return _Premium32!!
    }

@Suppress("ObjectPropertyName")
private var _Premium32: ImageVector? = null
