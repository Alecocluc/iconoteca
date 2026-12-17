package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerBluetooth20: ImageVector
    get() {
        if (_SpeakerBluetooth20 != null) {
            return _SpeakerBluetooth20!!
        }
        _SpeakerBluetooth20 = ImageVector.Builder(
            name = "SpeakerBluetooth20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.32f, 2.27f)
                arcToRelative(1f, 1f, 0f, false, true, 1.68f, 0.74f)
                verticalLineToRelative(13.98f)
                arcToRelative(1f, 1f, 0f, false, true, -1.68f, 0.74f)
                lineToRelative(-3.88f, -3.6f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6.1f, 14f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineToRelative(-5f)
                curveTo(2f, 6.67f, 2.67f, 6f, 3.5f, 6f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.34f, -0.13f)
                lineToRelative(3.88f, -3.6f)
                close()
                moveToRelative(0.68f, 0.74f)
                lineTo(7.12f, 6.6f)
                curveToRelative(-0.27f, 0.26f, -0.64f, 0.4f, -1.02f, 0.4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.6f)
                curveToRelative(0.38f, 0f, 0.75f, 0.14f, 1.02f, 0.4f)
                lineTo(11f, 17f)
                verticalLineTo(3f)
                close()
                moveToRelative(4.85f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.35f)
                verticalLineToRelative(3.46f)
                lineToRelative(-1.19f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.62f, 0.78f)
                lineTo(14.7f, 10f)
                lineToRelative(-1.51f, 1.21f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.62f, 0.78f)
                lineToRelative(1.19f, -0.95f)
                verticalLineToRelative(3.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, -0.74f)
                lineTo(16.3f, 10f)
                lineToRelative(2.01f, -1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.04f, -0.74f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveToRelative(1.4f, 6.9f)
                lineTo(16f, 13.28f)
                verticalLineToRelative(-2.25f)
                lineToRelative(1.25f, 1f)
                close()
                moveTo(16f, 6.7f)
                lineToRelative(1.25f, 1.25f)
                lineToRelative(-1.25f, 1f)
                verticalLineTo(6.71f)
                close()
            }
        }.build()
        return _SpeakerBluetooth20!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerBluetooth20: ImageVector? = null
