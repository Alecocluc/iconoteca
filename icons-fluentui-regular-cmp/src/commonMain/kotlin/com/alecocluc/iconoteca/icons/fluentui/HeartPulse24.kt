package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeartPulse24: ImageVector
    get() {
        if (_HeartPulse24 != null) {
            return _HeartPulse24!!
        }
        _HeartPulse24 = ImageVector.Builder(
            name = "HeartPulse24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.82f, 5.58f)
                lineTo(12f, 6.4f)
                lineToRelative(-0.82f, -0.82f)
                arcTo(5.37f, 5.37f, 0f, false, false, 2.25f, 11f)
                horizontalLineToRelative(1.6f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 6.27f, -4.36f)
                lineTo(11.47f, 8f)
                curveToRelative(0.3f, 0.3f, 0.79f, 0.29f, 1.08f, -0.02f)
                lineToRelative(1.33f, -1.34f)
                arcTo(3.88f, 3.88f, 0f, false, true, 20.15f, 11f)
                horizontalLineToRelative(1.6f)
                arcToRelative(5.37f, 5.37f, 0f, false, false, -8.93f, -5.42f)
                close()
                moveToRelative(-1.35f, 15.5f)
                lineTo(4.89f, 14.5f)
                horizontalLineToRelative(2.12f)
                lineTo(12f, 19.47f)
                lineToRelative(4.99f, -4.98f)
                horizontalLineToRelative(2.12f)
                lineToRelative(-6.58f, 6.58f)
                curveToRelative(-0.3f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                close()
                moveTo(9.42f, 8.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.35f, 0.02f)
                lineTo(6.38f, 12f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.1f)
                curveToRelative(0.3f, 0f, 0.56f, -0.17f, 0.69f, -0.43f)
                lineToRelative(1.23f, -2.6f)
                lineToRelative(2.56f, 5.11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.28f, 0.1f)
                lineToRelative(2.7f, -3.73f)
                lineToRelative(1.13f, 1.3f)
                curveToRelative(0.14f, 0.16f, 0.34f, 0.25f, 0.56f, 0.25f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.91f)
                lineToRelative(-1.53f, -1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.17f, 0.05f)
                lineToRelative(-2.52f, 3.5f)
                lineToRelative(-2.7f, -5.4f)
                close()
            }
        }.build()
        return _HeartPulse24!!
    }

@Suppress("ObjectPropertyName")
private var _HeartPulse24: ImageVector? = null
