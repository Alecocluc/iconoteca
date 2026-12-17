package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LiveOff20: ImageVector
    get() {
        if (_LiveOff20 != null) {
            return _LiveOff20!!
        }
        _LiveOff20 = ImageVector.Builder(
            name = "LiveOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.27f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-6.79f, -6.78f)
                curveToRelative(-0.11f, 0.04f, -0.23f, 0.06f, -0.36f, 0.06f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.2f, -1.62f)
                lineToRelative(-2.2f, -2.2f)
                arcTo(4.25f, 4.25f, 0f, false, false, 7f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.71f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -0.4f, -6.99f)
                lineTo(4.65f, 5.48f)
                arcToRelative(7f, 7f, 0f, false, false, 0.4f, 9.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(8f, 8f, 0f, false, true, -0.4f, -10.88f)
                lineToRelative(-1.8f, -1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(12.8f, 2.07f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 0.92f, 10.23f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(7f, 7f, 0f, false, false, -0.9f, -8.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(13f, 6.3f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 0.86f, 6.28f)
                lineToRelative(-0.74f, -0.74f)
                arcTo(4.25f, 4.25f, 0f, false, false, 13f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _LiveOff20!!
    }

@Suppress("ObjectPropertyName")
private var _LiveOff20: ImageVector? = null
