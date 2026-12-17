package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Connected48: ImageVector
    get() {
        if (_Connected48 != null) {
            return _Connected48!!
        }
        _Connected48 = ImageVector.Builder(
            name = "Connected48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38f, 4f)
                arcToRelative(6f, 6f, 0f, true, true, -3.27f, 11.03f)
                lineToRelative(-5.7f, 5.7f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, 0f, 6.53f)
                lineToRelative(5.7f, 5.7f)
                arcToRelative(6f, 6f, 0f, true, true, -1.77f, 1.77f)
                lineToRelative(-5.7f, -5.7f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, -6.53f, 0f)
                lineToRelative(-5.7f, 5.7f)
                arcToRelative(6f, 6f, 0f, true, true, -1.77f, -1.77f)
                lineToRelative(5.7f, -5.7f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, 0f, -6.53f)
                lineToRelative(-5.7f, -5.7f)
                arcToRelative(6f, 6f, 0f, true, true, 1.77f, -1.77f)
                lineToRelative(5.7f, 5.7f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, 6.53f, 0f)
                lineToRelative(5.7f, -5.7f)
                arcTo(6f, 6f, 0f, false, true, 38f, 4f)
                close()
                moveTo(10f, 34.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(28f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-14f, -14f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-14f, -14f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(28f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _Connected48!!
    }

@Suppress("ObjectPropertyName")
private var _Connected48: ImageVector? = null
