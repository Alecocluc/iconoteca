package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOff20: ImageVector
    get() {
        if (_StarOff20 != null) {
            return _StarOff20!!
        }
        _StarOff20 = ImageVector.Builder(
            name = "StarOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.86f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, 0.7f)
                lineToRelative(4.1f, 4.1f)
                lineToRelative(-3.4f, 0.49f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, 1.7f)
                lineToRelative(3.13f, 3.05f)
                lineToRelative(-0.74f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 1.05f)
                lineTo(10f, 15.51f)
                lineToRelative(3.86f, 2.03f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, -1.05f)
                lineToRelative(-0.1f, -0.57f)
                lineToRelative(1.94f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(11.72f, 10.04f)
                lineToRelative(0.05f, 0.32f)
                lineToRelative(-6.87f, -6.88f)
                lineTo(9.1f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(1.93f, 3.91f)
                lineToRelative(4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, 1.7f)
                lineToRelative(-3.12f, 3.05f)
                close()
            }
        }.build()
        return _StarOff20!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff20: ImageVector? = null
