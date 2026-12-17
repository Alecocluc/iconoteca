package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartPulse32: ImageVector
    get() {
        if (_HeartPulse32 != null) {
            return _HeartPulse32!!
        }
        _HeartPulse32 = ImageVector.Builder(
            name = "HeartPulse32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.03f, 6.12f)
                arcTo(7.63f, 7.63f, 0f, false, false, 2.61f, 14.5f)
                horizontalLineTo(7.7f)
                lineToRelative(2.14f, -3.74f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.4f, 0.12f)
                lineToRelative(2.17f, 4.32f)
                lineToRelative(1.58f, -2.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.62f, -0.45f)
                lineToRelative(2.3f, 1.92f)
                horizontalLineToRelative(5.56f)
                arcToRelative(7.7f, 7.7f, 0f, false, false, -12.6f, -8.27f)
                lineToRelative(-0.86f, 0.85f)
                lineToRelative(-0.97f, -0.96f)
                close()
                moveToRelative(0.24f, 22.56f)
                lineToRelative(-8.6f, -9.18f)
                horizontalLineToRelative(2.47f)
                curveToRelative(0.9f, 0f, 1.73f, -0.48f, 2.17f, -1.26f)
                lineToRelative(0.54f, -0.94f)
                lineToRelative(1.91f, 3.82f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.26f, 0.35f)
                lineToRelative(2.43f, -3.34f)
                lineToRelative(0.95f, 0.79f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.6f, 0.58f)
                horizontalLineToRelative(2.47f)
                lineToRelative(-8.75f, 9.19f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, 0f)
                close()
                moveToRelative(-2.38f, -17.13f)
                arcToRelative(1f, 1f, 0f, false, false, -1.75f, -0.07f)
                lineTo(8.44f, 16f)
                horizontalLineTo(2.66f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 0.86f, -0.49f)
                lineToRelative(2.06f, -3.43f)
                lineToRelative(3.19f, 6.37f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, 0.14f)
                lineToRelative(3.37f, -4.64f)
                lineToRelative(2.18f, 1.82f)
                arcTo(1f, 1f, 0f, false, false, 23f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.64f)
                lineToRelative(-2.72f, -2.27f)
                arcToRelative(1f, 1f, 0f, false, false, -1.45f, 0.18f)
                lineToRelative(-3.03f, 4.17f)
                lineToRelative(-3.27f, -6.53f)
                close()
            }
        }.build()
        return _HeartPulse32!!
    }

@Suppress("ObjectPropertyName")
private var _HeartPulse32: ImageVector? = null
