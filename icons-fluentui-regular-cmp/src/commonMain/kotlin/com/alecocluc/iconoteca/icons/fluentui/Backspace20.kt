package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backspace20: ImageVector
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
                moveTo(9.15f, 7.15f)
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
                moveTo(6.59f, 4.66f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.29f, 4f)
                horizontalLineToRelative(7.21f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.7f, -0.66f)
                lineToRelative(-3.78f, -3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.68f)
                lineToRelative(3.79f, -3.5f)
                close()
                moveToRelative(1.7f, 0.34f)
                curveToRelative(-0.38f, 0f, -0.75f, 0.14f, -1.03f, 0.4f)
                lineTo(3.48f, 8.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.2f)
                lineToRelative(3.78f, 3.5f)
                curveToRelative(0.28f, 0.26f, 0.65f, 0.4f, 1.02f, 0.4f)
                horizontalLineToRelative(7.22f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8.28f)
                close()
            }
        }.build()
        return _Backspace20!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace20: ImageVector? = null
