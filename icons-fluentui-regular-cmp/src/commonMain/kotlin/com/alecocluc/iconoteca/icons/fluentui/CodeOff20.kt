package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeOff20: ImageVector
    get() {
        if (_CodeOff20 != null) {
            return _CodeOff20!!
        }
        _CodeOff20 = ImageVector.Builder(
            name = "CodeOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-6.96f, -6.95f)
                lineToRelative(-2.22f, 5.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(2.39f, -6.2f)
                lineToRelative(-3.45f, -3.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, 0.16f)
                lineTo(3.16f, 10f)
                lineToRelative(2.72f, 3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.66f)
                lineToRelative(-3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.66f)
                lineToRelative(3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.2f, -0.14f)
                lineTo(2.16f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(12.02f, 4.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.05f)
                lineToRelative(3f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.66f)
                lineToRelative(-2.28f, 2.65f)
                lineToRelative(-0.7f, -0.7f)
                lineToRelative(1.94f, -2.28f)
                lineToRelative(-2.72f, -3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, -0.71f)
                close()
                moveToRelative(-2.14f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, 0.36f)
                lineToRelative(-2f, 5.17f)
                lineToRelative(-0.77f, -0.77f)
                lineToRelative(1.83f, -4.76f)
                close()
            }
        }.build()
        return _CodeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CodeOff20: ImageVector? = null
