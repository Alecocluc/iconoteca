package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashOff20: ImageVector
    get() {
        if (_FlashOff20 != null) {
            return _FlashOff20!!
        }
        _FlashOff20 = ImageVector.Builder(
            name = "FlashOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.27f, 5.98f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-5.3f, -5.29f)
                lineToRelative(-5f, 5.11f)
                curveToRelative(-0.75f, 0.79f, -2.05f, 0.06f, -1.8f, -1f)
                lineTo(6.24f, 12f)
                horizontalLineTo(4.96f)
                curveToRelative(-0.7f, 0f, -1.21f, -0.68f, -1.02f, -1.36f)
                lineToRelative(1.33f, -4.66f)
                close()
                moveToRelative(5.88f, 5.88f)
                lineTo(6.08f, 6.79f)
                lineTo(4.9f, 10.92f)
                curveToRelative(-0.01f, 0.04f, 0.02f, 0.08f, 0.06f, 0.08f)
                horizontalLineToRelative(1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.62f)
                lineToRelative(-1.33f, 5.3f)
                verticalLineToRelative(0.04f)
                lineToRelative(0.03f, 0.03f)
                lineToRelative(0.04f, 0.01f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.02f, -0.02f)
                lineToRelative(5.02f, -5.12f)
                close()
                moveToRelative(3.66f, -3.74f)
                lineToRelative(-2.26f, 2.3f)
                lineToRelative(0.7f, 0.72f)
                lineToRelative(2.28f, -2.32f)
                curveToRelative(0.65f, -0.68f, 0.18f, -1.82f, -0.76f, -1.82f)
                horizontalLineTo(12.2f)
                lineToRelative(1.27f, -3.6f)
                curveToRelative(0.23f, -0.69f, -0.28f, -1.4f, -1.01f, -1.4f)
                horizontalLineTo(7.21f)
                curveToRelative(-0.47f, 0f, -0.89f, 0.31f, -1.02f, 0.77f)
                lineTo(5.9f, 3.78f)
                lineToRelative(0.81f, 0.8f)
                lineToRelative(0.44f, -1.53f)
                curveToRelative(0f, -0.03f, 0.03f, -0.05f, 0.06f, -0.05f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.04f, 0f, 0.07f, 0.04f, 0.06f, 0.08f)
                lineToRelative(-1.5f, 4.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0.67f)
                horizontalLineToRelative(3.3f)
                lineToRelative(0.02f, 0.04f)
                lineToRelative(0.01f, 0.05f)
                lineToRelative(-0.02f, 0.03f)
                close()
            }
        }.build()
        return _FlashOff20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOff20: ImageVector? = null
