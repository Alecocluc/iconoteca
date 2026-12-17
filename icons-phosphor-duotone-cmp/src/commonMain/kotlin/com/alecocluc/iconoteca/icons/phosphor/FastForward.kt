package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 128f)
                arcToRelative(7.76f, 7.76f, 0f, false, true, -3.63f, 6.59f)
                lineTo(44.18f, 190.74f)
                arcTo(7.91f, 7.91f, 0f, false, true, 32f, 184.15f)
                verticalLineTo(71.85f)
                arcToRelative(7.91f, 7.91f, 0f, false, true, 12.18f, -6.59f)
                lineToRelative(88.19f, 56.15f)
                arcTo(7.76f, 7.76f, 0f, false, true, 136f, 128f)
                close()
                moveToRelative(100.37f, -6.59f)
                lineTo(148.18f, 65.26f)
                arcTo(7.91f, 7.91f, 0f, false, false, 136f, 71.85f)
                verticalLineToRelative(112.3f)
                arcToRelative(7.91f, 7.91f, 0f, false, false, 12.18f, 6.59f)
                lineToRelative(88.19f, -56.15f)
                arcTo(7.8f, 7.8f, 0f, false, false, 236.37f, 121.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.67f, 114.66f)
                lineTo(152.48f, 58.5f)
                arcTo(15.91f, 15.91f, 0f, false, false, 128f, 71.84f)
                verticalLineToRelative(37.3f)
                lineTo(48.48f, 58.5f)
                arcTo(15.91f, 15.91f, 0f, false, false, 24f, 71.84f)
                verticalLineTo(184.16f)
                arcTo(15.92f, 15.92f, 0f, false, false, 48.48f, 197.5f)
                lineTo(128f, 146.86f)
                verticalLineToRelative(37.3f)
                arcToRelative(15.92f, 15.92f, 0f, false, false, 24.48f, 13.34f)
                lineToRelative(88.19f, -56.16f)
                arcToRelative(15.8f, 15.8f, 0f, false, false, 0f, -26.68f)
                close()
                moveTo(40f, 183.94f)
                verticalLineTo(72.07f)
                lineTo(127.82f, 128f)
                close()
                moveToRelative(104f, 0f)
                verticalLineTo(72.07f)
                lineTo(231.82f, 128f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
