package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Hexagon20: ImageVector
    get() {
        if (_Hexagon20 != null) {
            return _Hexagon20!!
        }
        _Hexagon20 = ImageVector.Builder(
            name = "Hexagon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.83f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.25f)
                lineToRelative(-3.17f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.5f)
                lineToRelative(3.17f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.25f)
                horizontalLineToRelative(6.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.25f)
                lineToRelative(3.17f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.5f)
                lineToRelative(-3.17f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.25f)
                horizontalLineTo(6.83f)
                close()
                moveToRelative(-1.3f, -0.25f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.83f, 3f)
                horizontalLineToRelative(6.35f)
                curveToRelative(0.53f, 0f, 1.03f, 0.29f, 1.3f, 0.75f)
                lineToRelative(3.17f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 1.5f)
                lineToRelative(-3.17f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, 0.75f)
                horizontalLineTo(6.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -0.75f)
                lineToRelative(-3.18f, -5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.5f)
                lineToRelative(3.18f, -5.5f)
                close()
            }
        }.build()
        return _Hexagon20!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon20: ImageVector? = null
