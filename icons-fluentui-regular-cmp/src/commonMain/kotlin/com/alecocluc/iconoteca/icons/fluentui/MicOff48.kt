package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicOff48: ImageVector
    get() {
        if (_MicOff48 != null) {
            return _MicOff48!!
        }
        _MicOff48 = ImageVector.Builder(
            name = "MicOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 17.77f)
                lineTo(4.62f, 6.38f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                lineToRelative(37f, 37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineToRelative(-8.78f, -8.77f)
                arcTo(13.94f, 13.94f, 0f, false, true, 25f, 37.7f)
                verticalLineToRelative(5.04f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-5.08f)
                arcTo(14f, 14f, 0f, false, true, 10f, 23.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(11.5f, 11.5f, 0f, false, false, 18.56f, 9.08f)
                lineToRelative(-2.36f, -2.36f)
                arcTo(8f, 8f, 0f, false, true, 16f, 24f)
                verticalLineToRelative(-6.23f)
                close()
                moveToRelative(10.9f, 10.9f)
                lineToRelative(-8.4f, -8.4f)
                verticalLineTo(24f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 8.4f, 4.67f)
                close()
                moveTo(29.5f, 24f)
                verticalLineToRelative(0.2f)
                lineToRelative(2.15f, 2.15f)
                arcTo(8f, 8f, 0f, false, false, 32f, 24f)
                verticalLineTo(12f)
                arcToRelative(8f, 8f, 0f, false, false, -15.9f, -1.21f)
                lineToRelative(2.4f, 2.4f)
                verticalLineTo(12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(4.76f, 4.95f)
                lineToRelative(1.84f, 1.85f)
                curveToRelative(1.2f, -2.07f, 1.9f, -4.48f, 1.9f, -7.05f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                curveToRelative(0f, 1.87f, -0.45f, 3.64f, -1.24f, 5.2f)
                close()
            }
        }.build()
        return _MicOff48!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff48: ImageVector? = null
