package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Infinity: ImageVector
    get() {
        if (_Infinity != null) {
            return _Infinity!!
        }
        _Infinity = ImageVector.Builder(
            name = "Infinity",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(225.94f, 161.94f)
                arcToRelative(48f, 48f, 0f, false, true, -67.88f, 0f)
                lineTo(128f, 128f)
                lineToRelative(30.06f, -33.94f)
                arcToRelative(48f, 48f, 0f, false, true, 67.88f, 67.88f)
                close()
                moveTo(30.06f, 94.06f)
                arcToRelative(48f, 48f, 0f, false, false, 67.88f, 67.88f)
                lineTo(128f, 128f)
                lineTo(97.94f, 94.06f)
                arcTo(48f, 48f, 0f, false, false, 30.06f, 94.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 128f)
                arcToRelative(56f, 56f, 0f, false, true, -95.6f, 39.6f)
                lineToRelative(-0.33f, -0.35f)
                lineTo(92.12f, 99.55f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 56.9f)
                lineToRelative(8.52f, -9.62f)
                arcToRelative(8f, 8f, 0f, true, true, 12f, 10.61f)
                lineToRelative(-8.69f, 9.81f)
                lineToRelative(-0.33f, 0.35f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -79.2f)
                lineToRelative(0.33f, 0.35f)
                lineToRelative(59.95f, 67.7f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -56.9f)
                lineToRelative(-8.52f, 9.62f)
                arcToRelative(8f, 8f, 0f, true, true, -12f, -10.61f)
                lineToRelative(8.69f, -9.81f)
                lineToRelative(0.33f, -0.35f)
                arcTo(56f, 56f, 0f, false, true, 248f, 128f)
                close()
            }
        }.build()
        return _Infinity!!
    }

@Suppress("ObjectPropertyName")
private var _Infinity: ImageVector? = null
