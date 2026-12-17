package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Lightning: ImageVector
    get() {
        if (_Lightning != null) {
            return _Lightning!!
        }
        _Lightning = ImageVector.Builder(
            name = "Lightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 240f)
                lineToRelative(16f, -80f)
                lineTo(48f, 136f)
                lineTo(160f, 16f)
                lineTo(144f, 96f)
                lineToRelative(64f, 24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215.79f, 118.17f)
                arcToRelative(8f, 8f, 0f, false, false, -5f, -5.66f)
                lineTo(153.18f, 90.9f)
                lineToRelative(14.66f, -73.33f)
                arcToRelative(8f, 8f, 0f, false, false, -13.69f, -7f)
                lineToRelative(-112f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, 3f, 13f)
                lineToRelative(57.63f, 21.61f)
                lineTo(88.16f, 238.43f)
                arcToRelative(8f, 8f, 0f, false, false, 13.69f, 7f)
                lineToRelative(112f, -120f)
                arcTo(8f, 8f, 0f, false, false, 215.79f, 118.17f)
                close()
                moveTo(109.37f, 214f)
                lineToRelative(10.47f, -52.38f)
                arcToRelative(8f, 8f, 0f, false, false, -5f, -9.06f)
                lineTo(62f, 132.71f)
                lineToRelative(84.62f, -90.66f)
                lineTo(136.16f, 94.43f)
                arcToRelative(8f, 8f, 0f, false, false, 5f, 9.06f)
                lineToRelative(52.8f, 19.8f)
                close()
            }
        }.build()
        return _Lightning!!
    }

@Suppress("ObjectPropertyName")
private var _Lightning: ImageVector? = null
