package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PushPinSimpleSlash: ImageVector
    get() {
        if (_PushPinSimpleSlash != null) {
            return _PushPinSimpleSlash!!
        }
        _PushPinSimpleSlash = ImageVector.Builder(
            name = "PushPinSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.38f, 221.92f)
                arcToRelative(8f, 8f, 0f, false, true, -11.3f, -0.54f)
                lineTo(168.1f, 184f)
                horizontalLineTo(136f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(9.29f)
                lineTo(66.24f, 72f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                lineToRelative(160f, 176f)
                arcTo(8f, 8f, 0f, false, true, 213.38f, 221.92f)
                close()
                moveTo(190.5f, 161.07f)
                arcToRelative(8f, 8f, 0f, false, false, 13.79f, -6.77f)
                lineTo(185.54f, 48f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(91.25f)
                arcToRelative(8f, 8f, 0f, false, false, -5.92f, 13.38f)
                close()
            }
        }.build()
        return _PushPinSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimpleSlash: ImageVector? = null
