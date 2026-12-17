package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AppStoreLogo: ImageVector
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
                moveTo(244f, 160f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(200.67f)
                lineToRelative(17.66f, 29.89f)
                arcToRelative(12f, 12f, 0f, true, true, -20.66f, 12.21f)
                lineTo(140.9f, 118f)
                arcToRelative(12f, 12f, 0f, false, true, 20.66f, -12.2f)
                lineTo(186.48f, 148f)
                horizontalLineTo(232f)
                arcTo(12f, 12f, 0f, false, true, 244f, 160f)
                close()
                moveTo(133.15f, 148f)
                horizontalLineTo(97.39f)
                lineTo(162.33f, 38.11f)
                arcTo(12f, 12f, 0f, true, false, 141.67f, 25.9f)
                lineTo(128f, 49f)
                lineTo(114.33f, 25.9f)
                arcTo(12f, 12f, 0f, true, false, 93.67f, 38.11f)
                lineToRelative(20.39f, 34.51f)
                lineTo(69.52f, 148f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(133.15f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(58.83f, 189.67f)
                arcToRelative(12f, 12f, 0f, false, false, -16.43f, 4.22f)
                lineToRelative(-4.73f, 8f)
                arcTo(12f, 12f, 0f, true, false, 58.33f, 214.1f)
                lineToRelative(4.73f, -8f)
                arcTo(12f, 12f, 0f, false, false, 58.83f, 189.67f)
                close()
            }
        }.build()
        return _AppStoreLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppStoreLogo: ImageVector? = null
