package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartPulse20: ImageVector
    get() {
        if (_HeartPulse20 != null) {
            return _HeartPulse20!!
        }
        _HeartPulse20 = ImageVector.Builder(
            name = "HeartPulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.5f, 16.8f)
                lineToRelative(4.75f, -4.8f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.36f, -0.04f)
                lineToRelative(-3.86f, 3.9f)
                lineToRelative(-3.87f, -3.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.36f, 0.04f)
                horizontalLineToRelative(-1f)
                lineToRelative(4.75f, 4.8f)
                curveToRelative(0.26f, 0.27f, 0.69f, 0.27f, 0.95f, 0f)
                close()
                moveToRelative(6.22f, -12.49f)
                arcToRelative(4.42f, 4.42f, 0f, false, true, 0.98f, 4.7f)
                lineTo(17.5f, 9f)
                horizontalLineToRelative(-0.89f)
                curveToRelative(0.67f, -1.28f, 0.48f, -2.9f, -0.6f, -3.98f)
                arcTo(3.3f, 3.3f, 0f, false, false, 11.3f, 5f)
                lineToRelative(-0.95f, 0.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                lineTo(8.68f, 5f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, -4.7f, -0.01f)
                arcTo(3.4f, 3.4f, 0f, false, false, 3.41f, 9f)
                horizontalLineTo(2.5f)
                lineToRelative(-0.18f, 0.01f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 0.94f, -4.74f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 6.13f, 0.02f)
                lineToRelative(0.6f, 0.61f)
                lineToRelative(0.6f, -0.6f)
                lineToRelative(0.1f, -0.1f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 6.03f, 0.11f)
                close()
                moveToRelative(-8.76f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineTo(5.47f, 10f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.3f)
                lineTo(7.5f, 7.79f)
                lineToRelative(2.04f, 4.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.88f, 0.08f)
                lineToRelative(2.15f, -3.43f)
                lineToRelative(1.3f, 1.49f)
                curveToRelative(0.1f, 0.1f, 0.24f, 0.17f, 0.38f, 0.17f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3.02f)
                lineToRelative(-1.6f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.8f, 0.06f)
                lineToRelative(-2f, 3.18f)
                lineToRelative(-2.12f, -5.1f)
                close()
            }
        }.build()
        return _HeartPulse20!!
    }

@Suppress("ObjectPropertyName")
private var _HeartPulse20: ImageVector? = null
