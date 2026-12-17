package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hexagon28: ImageVector
    get() {
        if (_Hexagon28 != null) {
            return _Hexagon28!!
        }
        _Hexagon28 = ImageVector.Builder(
            name = "Hexagon28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.39f, 3f)
                curveToRelative(-0.97f, 0f, -1.87f, 0.51f, -2.37f, 1.35f)
                lineTo(2.14f, 12.6f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 2.8f)
                lineToRelative(4.88f, 8.25f)
                curveToRelative(0.5f, 0.84f, 1.4f, 1.35f, 2.37f, 1.35f)
                horizontalLineToRelative(9.22f)
                curveToRelative(0.97f, 0f, 1.87f, -0.51f, 2.37f, -1.35f)
                lineToRelative(4.88f, -8.25f)
                curveToRelative(0.52f, -0.86f, 0.52f, -1.94f, 0f, -2.8f)
                lineToRelative(-4.88f, -8.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.6f, 3f)
                horizontalLineTo(9.39f)
                close()
                moveToRelative(-7.25f, 9.6f)
                lineToRelative(0.64f, 0.38f)
                lineToRelative(-0.64f, -0.38f)
                close()
            }
        }.build()
        return _Hexagon28!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon28: ImageVector? = null
