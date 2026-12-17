package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Hexagon28: ImageVector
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
                moveTo(9.39f, 4.5f)
                curveToRelative(-0.44f, 0f, -0.85f, 0.23f, -1.08f, 0.61f)
                lineToRelative(-4.88f, 8.25f)
                curveToRelative(-0.23f, 0.4f, -0.23f, 0.88f, 0f, 1.28f)
                lineToRelative(4.88f, 8.25f)
                curveToRelative(0.23f, 0.38f, 0.64f, 0.61f, 1.08f, 0.61f)
                horizontalLineToRelative(9.22f)
                curveToRelative(0.44f, 0f, 0.85f, -0.23f, 1.08f, -0.61f)
                lineToRelative(4.88f, -8.25f)
                curveToRelative(0.24f, -0.4f, 0.24f, -0.88f, 0f, -1.28f)
                lineTo(19.7f, 5.11f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.08f, -0.61f)
                horizontalLineTo(9.39f)
                close()
                moveToRelative(-2.37f, -0.15f)
                curveTo(7.52f, 3.5f, 8.42f, 3f, 9.4f, 3f)
                horizontalLineToRelative(9.22f)
                curveToRelative(0.97f, 0f, 1.87f, 0.51f, 2.37f, 1.35f)
                lineToRelative(4.88f, 8.25f)
                curveToRelative(0.52f, 0.86f, 0.52f, 1.94f, 0f, 2.8f)
                lineToRelative(-4.88f, 8.25f)
                curveToRelative(-0.5f, 0.84f, -1.4f, 1.35f, -2.37f, 1.35f)
                horizontalLineTo(9.39f)
                curveToRelative(-0.97f, 0f, -1.87f, -0.51f, -2.37f, -1.35f)
                lineTo(2.14f, 15.4f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -2.8f)
                lineToRelative(4.88f, -8.25f)
                close()
            }
        }.build()
        return _Hexagon28!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon28: ImageVector? = null
