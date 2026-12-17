package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartPulse32: ImageVector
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
                moveTo(4.37f, 5.99f)
                curveToRelative(3f, -2.86f, 7.73f, -2.8f, 10.66f, 0.13f)
                lineToRelative(0.97f, 0.96f)
                lineToRelative(0.86f, -0.85f)
                arcToRelative(7.7f, 7.7f, 0f, false, true, 12.6f, 8.27f)
                horizontalLineToRelative(-2.22f)
                arcToRelative(5.7f, 5.7f, 0f, false, false, -8.97f, -6.86f)
                lineTo(16.71f, 9.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-1.67f, -1.68f)
                arcToRelative(5.63f, 5.63f, 0f, false, false, -8.76f, 6.97f)
                horizontalLineTo(2.61f)
                arcToRelative(7.63f, 7.63f, 0f, false, true, 1.76f, -8.51f)
                close()
                moveToRelative(18.34f, 13.5f)
                horizontalLineToRelative(2.76f)
                lineToRelative(-8.75f, 9.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, 0f)
                lineToRelative(-8.6f, -9.2f)
                horizontalLineToRelative(2.72f)
                lineToRelative(6.62f, 7.05f)
                lineToRelative(6.7f, -7.04f)
                close()
                moveToRelative(-9.82f, -7.94f)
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
