package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Dismiss32: ImageVector
    get() {
        if (_Dismiss32 != null) {
            return _Dismiss32!!
        }
        _Dismiss32 = ImageVector.Builder(
            name = "Dismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(16f, 15.29f)
                lineTo(4.85f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(15.29f, 16f)
                lineTo(4.15f, 27.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(16f, 16.71f)
                lineToRelative(11.15f, 11.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(16.71f, 16f)
                lineTo(27.85f, 4.85f)
                close()
            }
        }.build()
        return _Dismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss32: ImageVector? = null
