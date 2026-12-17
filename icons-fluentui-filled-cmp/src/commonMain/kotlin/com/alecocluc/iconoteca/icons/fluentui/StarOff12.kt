package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarOff12: ImageVector
    get() {
        if (_StarOff12 != null) {
            return _StarOff12!!
        }
        _StarOff12 = ImageVector.Builder(
            name = "StarOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.85f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.08f, 2.09f)
                lineToRelative(-1.54f, 0.22f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.45f, 1.36f)
                lineToRelative(1.8f, 1.76f)
                lineToRelative(-0.42f, 2.47f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 1.16f, 0.85f)
                lineTo(6f, 9.43f)
                lineToRelative(2.22f, 1.17f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, 1.15f, -0.52f)
                lineToRelative(0.78f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-9f, -9f)
                close()
                moveToRelative(8.9f, 4.37f)
                lineTo(9.19f, 7.06f)
                lineTo(4.75f, 2.63f)
                lineToRelative(0.53f, -1.08f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.44f, 0f)
                lineTo(7.83f, 3.8f)
                lineToRelative(2.49f, 0.36f)
                curveToRelative(0.65f, 0.1f, 0.91f, 0.9f, 0.44f, 1.36f)
                close()
            }
        }.build()
        return _StarOff12!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff12: ImageVector? = null
