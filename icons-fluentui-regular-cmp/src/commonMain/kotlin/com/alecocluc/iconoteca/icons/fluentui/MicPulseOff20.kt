package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicPulseOff20: ImageVector
    get() {
        if (_MicPulseOff20 != null) {
            return _MicPulseOff20!!
        }
        _MicPulseOff20 = ImageVector.Builder(
            name = "MicPulseOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6.7f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3.2f, 3f)
                curveToRelative(0.12f, -0.4f, 0.27f, -0.76f, 0.46f, -1.11f)
                arcTo(2f, 2f, 0f, false, true, 7f, 10f)
                verticalLineTo(7.7f)
                lineToRelative(3.98f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 6.37f, 6.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.84f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6f, 6.71f)
                close()
                moveToRelative(9.11f, 9.12f)
                lineToRelative(-0.15f, 0.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, -0.02f)
                lineToRelative(-0.64f, -1.8f)
                lineToRelative(-0.22f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.3f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.38f)
                lineToRelative(0.33f, -0.76f)
                lineToRelative(2.4f, 2.4f)
                close()
                moveTo(11f, 5f)
                verticalLineToRelative(3.88f)
                lineToRelative(0.82f, 0.82f)
                lineToRelative(0.18f, -0.1f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -5.84f, -0.96f)
                lineToRelative(0.84f, 0.84f)
                arcTo(2f, 2f, 0f, false, true, 11f, 5f)
                close()
                moveToRelative(7.56f, 11.44f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6f, -6f)
                lineToRelative(6f, 6f)
                close()
                moveTo(4.5f, 10f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9f, 14.5f)
                curveToRelative(0f, 0.82f, 0.18f, 1.6f, 0.5f, 2.3f)
                verticalLineToRelative(0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.02f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5f, -5.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
            }
        }.build()
        return _MicPulseOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MicPulseOff20: ImageVector? = null
