package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ColorFillAccent32: ImageVector
    get() {
        if (_ColorFillAccent32 != null) {
            return _ColorFillAccent32!!
        }
        _ColorFillAccent32 = ImageVector.Builder(
            name = "ColorFillAccent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.8f, 19.5f)
                curveToRelative(-0.15f, 0.41f, -0.3f, 0.95f, -0.3f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                curveToRelative(0f, -0.4f, -0.08f, -0.78f, -0.17f, -1.12f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28.5f, 22f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 26f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6f, 19.5f)
                horizontalLineToRelative(0.44f)
                lineToRelative(2.6f, 2.6f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 6.72f, 0f)
                lineToRelative(2.6f, -2.6f)
                horizontalLineToRelative(0.44f)
                close()
            }
        }.build()
        return _ColorFillAccent32!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFillAccent32: ImageVector? = null
