package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SkipForward: ImageVector
    get() {
        if (_SkipForward != null) {
            return _SkipForward!!
        }
        _SkipForward = ImageVector.Builder(
            name = "SkipForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(196.3f, 134.65f)
                lineTo(68.19f, 214.77f)
                arcTo(8f, 8f, 0f, false, true, 56f, 208.12f)
                verticalLineTo(47.88f)
                arcToRelative(8f, 8f, 0f, false, true, 12.19f, -6.65f)
                lineTo(196.3f, 121.35f)
                arcTo(7.83f, 7.83f, 0f, false, true, 196.3f, 134.65f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(69.23f)
                lineTo(72.43f, 34.45f)
                arcTo(15.95f, 15.95f, 0f, false, false, 48f, 47.88f)
                verticalLineTo(208.12f)
                arcToRelative(16f, 16f, 0f, false, false, 24.43f, 13.43f)
                lineTo(192f, 146.77f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 200f, 32f)
                close()
                moveTo(64f, 207.93f)
                verticalLineTo(48.05f)
                lineToRelative(127.84f, 80f)
                close()
            }
        }.build()
        return _SkipForward!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForward: ImageVector? = null
