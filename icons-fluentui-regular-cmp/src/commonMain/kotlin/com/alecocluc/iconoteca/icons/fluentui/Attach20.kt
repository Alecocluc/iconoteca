package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Attach20: ImageVector
    get() {
        if (_Attach20 != null) {
            return _Attach20!!
        }
        _Attach20 = ImageVector.Builder(
            name = "Attach20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.83f, 10.48f)
                lineToRelative(5.65f, -5.65f)
                arcToRelative(3f, 3f, 0f, false, true, 4.25f, 4.24f)
                lineTo(8f, 15.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(6f, -6.01f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.71f)
                lineToRelative(-6f, 6.01f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.53f, 3.54f)
                lineToRelative(6.71f, -6.72f)
                arcToRelative(4f, 4f, 0f, true, false, -5.65f, -5.66f)
                lineTo(4.12f, 9.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _Attach20!!
    }

@Suppress("ObjectPropertyName")
private var _Attach20: ImageVector? = null
