package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SportAmericanFootball20: ImageVector
    get() {
        if (_SportAmericanFootball20 != null) {
            return _SportAmericanFootball20!!
        }
        _SportAmericanFootball20 = ImageVector.Builder(
            name = "SportAmericanFootball20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.85f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(3f, -3f)
                close()
                moveTo(18f, 4.23f)
                arcTo(2.25f, 2.25f, 0f, false, false, 15.7f, 2f)
                curveToRelative(-5.62f, 0.07f, -9.12f, 2.15f, -11.18f, 4.96f)
                curveToRelative(-2.04f, 2.78f, -2.6f, 6.2f, -2.51f, 8.88f)
                curveToRelative(0.04f, 1.18f, 1f, 2.09f, 2.15f, 2.14f)
                curveToRelative(5.53f, 0.26f, 9.03f, -1.73f, 11.13f, -4.56f)
                curveToRelative(2.07f, -2.8f, 2.73f, -6.36f, 2.71f, -9.2f)
                close()
                moveTo(15.71f, 3f)
                curveToRelative(0.72f, 0f, 1.29f, 0.54f, 1.3f, 1.23f)
                curveToRelative(0f, 0.9f, -0.07f, 1.86f, -0.23f, 2.84f)
                lineToRelative(-3.84f, -3.84f)
                curveTo(13.79f, 3.09f, 14.7f, 3f, 15.7f, 3f)
                close()
                moveToRelative(-3.95f, 0.46f)
                lineToRelative(4.79f, 4.8f)
                curveToRelative(-0.39f, 1.6f, -1.04f, 3.19f, -2.07f, 4.56f)
                arcToRelative(10.01f, 10.01f, 0f, false, true, -6.1f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.03f, -0.02f)
                lineToRelative(-4.93f, -4.93f)
                arcToRelative(11.8f, 11.8f, 0f, false, true, 1.9f, -4.17f)
                arcToRelative(10.8f, 10.8f, 0f, false, true, 6.44f, -4.09f)
                close()
                moveTo(3.19f, 12.9f)
                lineToRelative(3.98f, 3.99f)
                curveToRelative(-0.9f, 0.11f, -1.89f, 0.15f, -2.96f, 0.1f)
                arcTo(1.24f, 1.24f, 0f, false, true, 3f, 15.81f)
                curveToRelative(-0.03f, -0.91f, 0.02f, -1.9f, 0.18f, -2.92f)
                close()
            }
        }.build()
        return _SportAmericanFootball20!!
    }

@Suppress("ObjectPropertyName")
private var _SportAmericanFootball20: ImageVector? = null
