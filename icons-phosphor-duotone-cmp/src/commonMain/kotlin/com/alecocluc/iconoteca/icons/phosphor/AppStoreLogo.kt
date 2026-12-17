package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AppStoreLogo: ImageVector
    get() {
        if (_AppStoreLogo != null) {
            return _AppStoreLogo!!
        }
        _AppStoreLogo = ImageVector.Builder(
            name = "AppStoreLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(179.64f, 160f)
                horizontalLineTo(76.36f)
                lineTo(128f, 72.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64.34f, 196.07f)
                lineToRelative(-9.45f, 16f)
                arcToRelative(8f, 8f, 0f, true, true, -13.78f, -8.14f)
                lineToRelative(9.46f, -16f)
                arcToRelative(8f, 8f, 0f, true, true, 13.77f, 8.14f)
                close()
                moveTo(232f, 152f)
                horizontalLineTo(184.2f)
                lineToRelative(-30.73f, -52f)
                arcToRelative(8f, 8f, 0f, true, false, -13.77f, 8.14f)
                lineToRelative(61.41f, 103.93f)
                arcToRelative(8f, 8f, 0f, false, false, 13.78f, -8.14f)
                lineTo(193.66f, 168f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-89.53f, 0f)
                horizontalLineTo(90.38f)
                lineTo(158.89f, 36.07f)
                arcToRelative(8f, 8f, 0f, false, false, -13.78f, -8.14f)
                lineTo(128f, 56.89f)
                lineToRelative(-17.11f, -29f)
                arcToRelative(8f, 8f, 0f, true, false, -13.78f, 8.14f)
                lineToRelative(21.6f, 36.55f)
                lineTo(71.8f, 152f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(142.47f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                close()
            }
        }.build()
        return _AppStoreLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppStoreLogo: ImageVector? = null
