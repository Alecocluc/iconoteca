package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarOff20: ImageVector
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
                moveTo(13.99f, 14.7f)
                lineToRelative(0.34f, 1.96f)
                lineToRelative(-3.86f, -2.03f)
                arcToRelative(1f, 1f, 0f, false, false, -0.93f, 0f)
                lineToRelative(-3.87f, 2.03f)
                lineToRelative(0.74f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.29f, -0.89f)
                lineTo(3f, 8.43f)
                lineToRelative(4.12f, -0.6f)
                lineTo(14f, 14.7f)
                close()
                moveToRelative(-0.11f, -3.23f)
                arcToRelative(1f, 1f, 0f, false, false, -0.13f, 0.16f)
                lineToRelative(0.88f, 0.88f)
                lineToRelative(-0.05f, -0.32f)
                lineToRelative(3.12f, -3.05f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, -1.7f)
                lineToRelative(-4.31f, -0.63f)
                lineTo(10.9f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                lineTo(7.76f, 5.63f)
                lineToRelative(0.74f, 0.75f)
                lineTo(10f, 3.34f)
                lineToRelative(1.93f, 3.91f)
                curveToRelative(0.15f, 0.3f, 0.43f, 0.5f, 0.75f, 0.55f)
                lineToRelative(4.32f, 0.63f)
                lineToRelative(-3.12f, 3.04f)
                close()
            }
        }.build()
        return _StarOff20!!
    }

@Suppress("ObjectPropertyName")
private var _StarOff20: ImageVector? = null
