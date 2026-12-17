package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PushPinSimpleSlash: ImageVector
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
                moveTo(85.25f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineToRelative(-8.85f)
                lineToRelative(19.17f, 108.64f)
                arcToRelative(6f, 6f, 0f, false, true, -4.86f, 7f)
                arcToRelative(5.41f, 5.41f, 0f, false, true, -1.05f, 0.1f)
                arcToRelative(6f, 6f, 0f, false, true, -5.9f, -5f)
                lineTo(171f, 46f)
                horizontalLineTo(91.25f)
                arcTo(6f, 6f, 0f, false, true, 85.25f, 40f)
                close()
                moveTo(212f, 220.44f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -0.4f)
                lineTo(169f, 182f)
                horizontalLineTo(134f)
                verticalLineToRelative(58f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(182f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(51f)
                lineTo(68.38f, 71.33f)
                lineTo(43.56f, 44f)
                arcTo(6f, 6f, 0f, false, true, 52.44f, 36f)
                lineToRelative(160f, 176f)
                arcTo(6f, 6f, 0f, false, true, 212f, 220.44f)
                close()
                moveToRelative(-54f, -50.44f)
                lineTo(78.58f, 82.56f)
                lineTo(63.15f, 170f)
                close()
            }
        }.build()
        return _PushPinSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimpleSlash: ImageVector? = null
