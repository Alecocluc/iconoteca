package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOff12: ImageVector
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
                moveToRelative(1.85f, 1.15f)
                lineToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.78f, -0.77f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.15f, 0.52f)
                lineTo(6f, 9.43f)
                lineTo(3.78f, 10.6f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.16f, -0.85f)
                lineToRelative(0.42f, -2.47f)
                lineToRelative(-1.8f, -1.76f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.45f, -1.36f)
                lineToRelative(1.54f, -0.22f)
                lineToRelative(-2.08f, -2.09f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                close()
                moveToRelative(6.38f, 7.79f)
                lineTo(4.11f, 4.82f)
                lineToRelative(-1.88f, 0.27f)
                lineToRelative(1.58f, 1.54f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.23f, 0.71f)
                lineToRelative(-0.37f, 2.18f)
                lineTo(5.63f, 8.5f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.74f, 0f)
                lineToRelative(1.96f, 1.03f)
                lineToRelative(-0.1f, -0.58f)
                close()
                moveToRelative(1.54f, -3.85f)
                lineToRelative(-1.3f, 1.26f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(1.58f, -1.54f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.44f, -1.36f)
                lineTo(7.83f, 3.8f)
                lineTo(6.72f, 1.55f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -1.44f, 0f)
                lineToRelative(-0.53f, 1.08f)
                lineToRelative(0.75f, 0.74f)
                lineToRelative(0.5f, -1.02f)
                lineToRelative(0.98f, 1.99f)
                curveToRelative(0.12f, 0.23f, 0.34f, 0.4f, 0.6f, 0.43f)
                lineToRelative(2.2f, 0.32f)
                close()
            }
        }.build()
        return _StarOff12!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff12: ImageVector? = null
