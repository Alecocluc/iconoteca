package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AppStoreLogo: ImageVector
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
            ) {
                moveTo(62.62f, 195.05f)
                lineToRelative(-9.45f, 16f)
                arcTo(6f, 6f, 0f, false, true, 42.83f, 205f)
                lineToRelative(9.46f, -16f)
                arcToRelative(6f, 6f, 0f, true, true, 10.33f, 6.1f)
                close()
                moveTo(232f, 154f)
                horizontalLineTo(183.06f)
                lineToRelative(-31.31f, -53f)
                arcToRelative(6f, 6f, 0f, true, false, -10.33f, 6.11f)
                lineToRelative(61.41f, 103.93f)
                arcToRelative(6f, 6f, 0f, false, false, 10.34f, -6.1f)
                lineToRelative(-23f, -38.95f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-89.53f, 0f)
                horizontalLineTo(86.88f)
                lineTo(157.17f, 35.05f)
                arcTo(6f, 6f, 0f, false, false, 146.83f, 29f)
                lineTo(128f, 60.82f)
                lineTo(109.17f, 29f)
                arcToRelative(6f, 6f, 0f, false, false, -10.34f, 6.1f)
                lineTo(121f, 72.62f)
                lineTo(72.94f, 154f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(142.47f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                close()
            }
        }.build()
        return _AppStoreLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppStoreLogo: ImageVector? = null
