package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartPulse24: ImageVector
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
                arcToRelative(5.38f, 5.38f, 0f, false, false, -8.93f, 5.44f)
                lineTo(2.5f, 11f)
                horizontalLineToRelative(3.24f)
                lineToRelative(1.43f, -3f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.15f, -0.03f)
                lineToRelative(1.95f, 3.91f)
                lineToRelative(1.56f, -2.15f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.74f, -0.13f)
                lineToRelative(1.22f, 1.4f)
                horizontalLineToRelative(3.71f)
                curveToRelative(0.08f, 0f, 0.17f, 0f, 0.25f, 0.02f)
                arcToRelative(5.37f, 5.37f, 0f, false, false, -8.93f, -5.44f)
                close()
                moveToRelative(-1.35f, 15.5f)
                lineTo(4.89f, 14.5f)
                horizontalLineToRelative(1.96f)
                curveToRelative(0.68f, 0f, 1.3f, -0.39f, 1.58f, -1f)
                lineToRelative(0.36f, -0.76f)
                lineToRelative(1.64f, 3.3f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.99f, 0.23f)
                lineToRelative(1.96f, -2.71f)
                lineToRelative(0.3f, 0.34f)
                curveToRelative(0.34f, 0.38f, 0.82f, 0.6f, 1.32f, 0.6f)
                horizontalLineToRelative(2.11f)
                lineToRelative(-6.58f, 6.58f)
                curveToRelative(-0.3f, 0.29f, -0.77f, 0.29f, -1.06f, 0f)
                close()
                moveTo(8.74f, 8f)
                curveToRelative(0.29f, 0f, 0.55f, 0.16f, 0.68f, 0.41f)
                lineToRelative(2.7f, 5.4f)
                lineToRelative(2.52f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.17f, -0.05f)
                lineTo(17.34f, 12f)
                horizontalLineToRelative(3.91f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.56f, -0.26f)
                lineToRelative(-1.13f, -1.29f)
                lineToRelative(-2.7f, 3.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.28f, -0.1f)
                lineToRelative(-2.56f, -5.13f)
                lineToRelative(-1.23f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, 0.43f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.63f)
                lineToRelative(1.7f, -3.57f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8.73f, 8f)
                close()
            }
        }.build()
        return _HeartPulse24!!
    }

@Suppress("ObjectPropertyName")
private var _HeartPulse24: ImageVector? = null
