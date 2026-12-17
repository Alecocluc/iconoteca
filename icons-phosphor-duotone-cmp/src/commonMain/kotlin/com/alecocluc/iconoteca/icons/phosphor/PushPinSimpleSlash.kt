package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PushPinSimpleSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(190.46f, 176f)
                horizontalLineTo(56f)
                lineTo(78.83f, 46.61f)
                arcTo(8f, 8f, 0f, false, true, 86.71f, 40f)
                horizontalLineTo(176f)
                lineToRelative(22.34f, 126.61f)
                arcTo(8f, 8f, 0f, false, true, 190.46f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(83.25f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-6.46f)
                lineToRelative(18.75f, 106.3f)
                arcToRelative(8f, 8f, 0f, false, true, -6.48f, 9.26f)
                arcToRelative(7.52f, 7.52f, 0f, false, true, -1.4f, 0.13f)
                arcToRelative(8f, 8f, 0f, false, true, -7.87f, -6.61f)
                lineTo(169.29f, 48f)
                horizontalLineToRelative(-78f)
                arcTo(8f, 8f, 0f, false, true, 83.25f, 40f)
                close()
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
                moveTo(153.55f, 168f)
                lineTo(79.84f, 86.92f)
                lineTo(65.54f, 168f)
                close()
            }
        }.build()
        return _PushPinSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PushPinSimpleSlash: ImageVector? = null
