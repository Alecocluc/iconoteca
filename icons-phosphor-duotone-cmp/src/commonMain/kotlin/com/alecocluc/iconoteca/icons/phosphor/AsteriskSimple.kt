package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AsteriskSimple: ImageVector
    get() {
        if (_AsteriskSimple != null) {
            return _AsteriskSimple!!
        }
        _AsteriskSimple = ImageVector.Builder(
            name = "AsteriskSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 128f)
                arcToRelative(72f, 72f, 0f, true, true, -72f, -72f)
                arcTo(72f, 72f, 0f, false, true, 200f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211f, 103.43f)
                lineToRelative(-70.13f, 28f)
                lineToRelative(49.47f, 63.61f)
                arcToRelative(8f, 8f, 0f, true, true, -12.63f, 9.82f)
                lineTo(128f, 141f)
                lineTo(78.32f, 204.91f)
                arcToRelative(8f, 8f, 0f, false, true, -12.63f, -9.82f)
                lineToRelative(49.47f, -63.61f)
                lineTo(45f, 103.43f)
                arcTo(8f, 8f, 0f, false, true, 51f, 88.57f)
                lineToRelative(69f, 27.61f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(76.18f)
                lineToRelative(69f, -27.61f)
                arcTo(8f, 8f, 0f, true, true, 211f, 103.43f)
                close()
            }
        }.build()
        return _AsteriskSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AsteriskSimple: ImageVector? = null
