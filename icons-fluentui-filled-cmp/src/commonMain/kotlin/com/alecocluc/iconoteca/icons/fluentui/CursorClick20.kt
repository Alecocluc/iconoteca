package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CursorClick20: ImageVector
    get() {
        if (_CursorClick20 != null) {
            return _CursorClick20!!
        }
        _CursorClick20 = ImageVector.Builder(
            name = "CursorClick20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(3.61f, 3.61f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                lineToRelative(1.42f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(3.6f, 4.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(7.78f, 0f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                lineTo(9.97f, 5.74f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.41f, -1.42f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                close()
                moveTo(2f, 7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(5.5f, 0.53f)
                verticalLineToRelative(9.26f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.36f)
                lineToRelative(2.56f, -2.56f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, -0.59f)
                horizontalLineToRelative(3.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.31f, -0.9f)
                lineTo(8.31f, 7.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.81f, 0.4f)
                close()
            }
        }.build()
        return _CursorClick20!!
    }

@Suppress("ObjectPropertyName")
private var _CursorClick20: ImageVector? = null
