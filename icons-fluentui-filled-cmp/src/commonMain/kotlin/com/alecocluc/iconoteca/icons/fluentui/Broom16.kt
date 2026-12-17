package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Broom16: ImageVector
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
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(10.9f, 5.81f)
                arcToRelative(4.78f, 4.78f, 0f, false, false, -0.71f, -0.7f)
                lineToRelative(3.96f, -3.96f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(4.65f, 6.19f)
                lineToRelative(-0.39f, 0.36f)
                lineToRelative(5.2f, 5.2f)
                lineToRelative(0.4f, -0.4f)
                arcToRelative(3.67f, 3.67f, 0f, true, false, -5.2f, -5.16f)
                close()
                moveTo(1.3f, 8.04f)
                lineToRelative(2.1f, -0.95f)
                lineToRelative(5.52f, 5.52f)
                lineToRelative(-0.95f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.81f, 0.14f)
                lineToRelative(-6f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, -0.8f)
                close()
            }
        }.build()
        return _Broom16!!
    }

@Suppress("ObjectPropertyName")
private var _Broom16: ImageVector? = null
