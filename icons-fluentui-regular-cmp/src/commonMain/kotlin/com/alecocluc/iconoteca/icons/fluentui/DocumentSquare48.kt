package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSquare48: ImageVector
    get() {
        if (_DocumentSquare48 != null) {
            return _DocumentSquare48!!
        }
        _DocumentSquare48 = ImageVector.Builder(
            name = "DocumentSquare48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.76f, 6f)
                curveToRelative(1.12f, 0f, 2.2f, 0.45f, 3f, 1.25f)
                lineToRelative(11f, 10.99f)
                curveToRelative(0.8f, 0.8f, 1.24f, 1.88f, 1.24f, 3f)
                verticalLineToRelative(16.51f)
                curveTo(42f, 40.1f, 40.1f, 42f, 37.75f, 42f)
                horizontalLineToRelative(-27.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 6f, 37.75f)
                verticalLineToRelative(-27.5f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(10.25f, 8.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(27.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(27.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(22f)
                horizontalLineToRelative(-9.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 26f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineTo(10.25f)
                close()
                moveToRelative(18.25f, 9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.23f)
                lineTo(28.5f, 9.52f)
                verticalLineToRelative(8.23f)
                close()
            }
        }.build()
        return _DocumentSquare48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare48: ImageVector? = null
