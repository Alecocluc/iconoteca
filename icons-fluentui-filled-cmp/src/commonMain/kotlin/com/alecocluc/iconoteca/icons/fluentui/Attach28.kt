package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Attach28: ImageVector
    get() {
        if (_Attach28 != null) {
            return _Attach28!!
        }
        _Attach28 = ImageVector.Builder(
            name = "Attach28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.04f, 5.47f)
                arcToRelative(5f, 5f, 0f, false, false, -7.08f, 0f)
                lineTo(3.7f, 16.7f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.42f)
                lineTo(13.54f, 4.05f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 9.92f)
                lineTo(12.63f, 24.78f)
                arcToRelative(4.18f, 4.18f, 0f, false, true, -5.9f, -5.9f)
                lineTo(17.54f, 8.03f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineTo(8.13f, 20.29f)
                arcToRelative(2.18f, 2.18f, 0f, false, false, 3.08f, 3.08f)
                lineToRelative(10.82f, -10.81f)
                arcToRelative(5f, 5f, 0f, false, false, 0.01f, -7.09f)
                close()
            }
        }.build()
        return _Attach28!!
    }

@Suppress("ObjectPropertyName")
private var _Attach28: ImageVector? = null
