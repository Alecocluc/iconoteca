package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hexagon16: ImageVector
    get() {
        if (_Hexagon16 != null) {
            return _Hexagon16!!
        }
        _Hexagon16 = ImageVector.Builder(
            name = "Hexagon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.4f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.3f, 0.75f)
                lineToRelative(-2.6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1.5f)
                lineToRelative(2.6f, 4.5f)
                curveToRelative(0.27f, 0.46f, 0.76f, 0.75f, 1.3f, 0.75f)
                horizontalLineToRelative(5.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -0.75f)
                lineToRelative(2.6f, -4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -1.5f)
                lineToRelative(-2.6f, -4.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.6f, 2f)
                horizontalLineTo(5.4f)
                close()
            }
        }.build()
        return _Hexagon16!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon16: ImageVector? = null
