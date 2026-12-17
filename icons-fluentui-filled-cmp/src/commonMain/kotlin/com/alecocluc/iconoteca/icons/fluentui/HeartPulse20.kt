package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartPulse20: ImageVector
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
                moveTo(9.39f, 4.29f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -6.13f, -0.02f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -0.94f, 4.74f)
                lineTo(2.5f, 9f)
                horizontalLineToRelative(2.3f)
                lineToRelative(1.32f, -3.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.76f, 0.01f)
                lineToRelative(1.39f, 3.32f)
                lineToRelative(0.96f, -1.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.4f, -0.19f)
                lineTo(14.93f, 9f)
                horizontalLineToRelative(2.57f)
                lineToRelative(0.2f, 0.01f)
                curveToRelative(0.61f, -1.57f, 0.29f, -3.42f, -0.98f, -4.7f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -6.13f, -0.01f)
                lineToRelative(-0.6f, 0.6f)
                lineToRelative(-0.6f, -0.61f)
                close()
                moveToRelative(0.16f, 12.51f)
                lineTo(4.8f, 12f)
                horizontalLineToRelative(1f)
                curveToRelative(0.6f, 0f, 1.15f, -0.36f, 1.38f, -0.91f)
                lineToRelative(0.3f, -0.72f)
                lineToRelative(1.14f, 2.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.65f, 0.22f)
                lineToRelative(1.43f, -2.28f)
                lineToRelative(0.42f, 0.48f)
                curveToRelative(0.29f, 0.32f, 0.7f, 0.51f, 1.13f, 0.51f)
                horizontalLineToRelative(1f)
                lineToRelative(-4.75f, 4.8f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -0.95f, 0f)
                close()
                moveTo(7.96f, 6.3f)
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
