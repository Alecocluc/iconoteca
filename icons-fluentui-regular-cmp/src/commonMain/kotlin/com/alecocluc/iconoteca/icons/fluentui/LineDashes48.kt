package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LineDashes48: ImageVector
    get() {
        if (_LineDashes48 != null) {
            return _LineDashes48!!
        }
        _LineDashes48 = ImageVector.Builder(
            name = "LineDashes48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.63f, 6.14f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.77f, -1.77f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.77f, 1.76f)
                lineToRelative(2.5f, -2.5f)
                close()
                moveToRelative(-8f, 6.23f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveToRelative(-9f, 10.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveToRelative(-9f, 7.24f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveToRelative(-9f, 9f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.77f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _LineDashes48!!
    }

@Suppress("ObjectPropertyName")
private var _LineDashes48: ImageVector? = null
