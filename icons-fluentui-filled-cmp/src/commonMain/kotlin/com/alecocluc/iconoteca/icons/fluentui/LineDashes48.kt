package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineDashes48: ImageVector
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
                moveTo(43.56f, 6.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineToRelative(-2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(-8f, 5.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-3f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(3f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
                moveToRelative(-9f, 11.12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineToRelative(-3f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(3f, -3f)
                close()
                moveToRelative(-9f, 6.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-3f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(3f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
                moveToRelative(-9f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-2f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                lineToRelative(2f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
            }
        }.build()
        return _LineDashes48!!
    }

@Suppress("ObjectPropertyName")
private var _LineDashes48: ImageVector? = null
