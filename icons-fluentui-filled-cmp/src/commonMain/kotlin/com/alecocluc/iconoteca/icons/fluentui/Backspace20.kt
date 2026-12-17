package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Backspace20: ImageVector
    get() {
        if (_Backspace20 != null) {
            return _Backspace20!!
        }
        _Backspace20 = ImageVector.Builder(
            name = "Backspace20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.28f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.7f, 0.66f)
                lineTo(2.8f, 8.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.68f)
                lineToRelative(3.79f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.7f, 0.66f)
                horizontalLineToRelative(7.21f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineTo(8.28f)
                close()
                moveToRelative(0.87f, 3.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(12f, 9.29f)
                lineToRelative(2.15f, -2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(12.71f, 10f)
                lineToRelative(2.14f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(12f, 10.71f)
                lineToRelative(-2.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.29f, 10f)
                lineTo(9.15f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _Backspace20!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace20: ImageVector? = null
