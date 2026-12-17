package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Broom16: ImageVector
    get() {
        if (_Broom16 != null) {
            return _Broom16!!
        }
        _Broom16 = ImageVector.Builder(
            name = "Broom16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.85f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(9.48f, 5.82f)
                arcToRelative(3.68f, 3.68f, 0f, false, false, -4.83f, 0.37f)
                lineToRelative(-0.68f, 0.64f)
                lineToRelative(-2.68f, 1.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.81f)
                lineToRelative(6f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, -0.14f)
                lineToRelative(1.22f, -2.67f)
                lineToRelative(0.68f, -0.69f)
                arcToRelative(3.67f, 3.67f, 0f, false, false, 0.33f, -4.83f)
                lineToRelative(4.67f, -4.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-10.7f, 6.7f)
                lineToRelative(4f, 4f)
                lineToRelative(-0.8f, 1.79f)
                lineToRelative(-4.99f, -4.98f)
                lineToRelative(1.78f, -0.81f)
                close()
                moveToRelative(4.6f, 3.2f)
                lineTo(4.97f, 7.25f)
                lineToRelative(0.37f, -0.34f)
                lineToRelative(0.01f, -0.02f)
                arcToRelative(2.67f, 2.67f, 0f, true, true, 3.8f, 3.75f)
                lineToRelative(-0.4f, 0.4f)
                close()
            }
        }.build()
        return _Broom16!!
    }

@Suppress("ObjectPropertyName")
private var _Broom16: ImageVector? = null
