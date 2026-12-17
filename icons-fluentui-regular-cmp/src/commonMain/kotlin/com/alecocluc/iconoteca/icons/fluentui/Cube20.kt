package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cube20: ImageVector
    get() {
        if (_Cube20 != null) {
            return _Cube20!!
        }
        _Cube20 = ImageVector.Builder(
            name = "Cube20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 6.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, 0.92f)
                lineToRelative(4.2f, 1.86f)
                verticalLineToRelative(4.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.82f)
                lineToRelative(4.2f, -1.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, -0.92f)
                lineTo(10f, 7.95f)
                lineToRelative(-4.3f, -1.9f)
                close()
                moveToRelative(5.6f, -3.56f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-5.76f, 2.3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 6.18f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.62f, 0.37f, 1.17f, 0.94f, 1.4f)
                lineToRelative(5.76f, 2.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.6f, 0f)
                lineToRelative(5.76f, -2.3f)
                curveToRelative(0.57f, -0.23f, 0.94f, -0.78f, 0.94f, -1.4f)
                verticalLineTo(6.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.94f, -1.4f)
                lineToRelative(-5.76f, -2.3f)
                close()
                moveToRelative(-2.23f, 0.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.86f, 0f)
                lineToRelative(5.76f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.31f, 0.47f)
                verticalLineToRelative(7.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.31f, 0.47f)
                lineToRelative(-5.76f, 2.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.86f, 0f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.31f, -0.47f)
                verticalLineTo(6.18f)
                curveToRelative(0f, -0.2f, 0.12f, -0.4f, 0.31f, -0.47f)
                lineToRelative(5.76f, -2.3f)
                close()
            }
        }.build()
        return _Cube20!!
    }

@Suppress("ObjectPropertyName")
private var _Cube20: ImageVector? = null
