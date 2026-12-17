package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SpeakerUsb20: ImageVector
    get() {
        if (_SpeakerUsb20 != null) {
            return _SpeakerUsb20!!
        }
        _SpeakerUsb20 = ImageVector.Builder(
            name = "SpeakerUsb20",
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
                moveTo(14f, 8f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.2f, 0.6f)
                lineToRelative(-1.3f, 1.8f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-1.4f)
                lineToRelative(-1.31f, -1.84f)
                arcToRelative(1f, 1f, 0f, false, true, -0.19f, -0.58f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _SpeakerUsb20!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerUsb20: ImageVector? = null
