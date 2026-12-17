package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pinwheel: ImageVector
    get() {
        if (_Pinwheel != null) {
            return _Pinwheel!!
        }
        _Pinwheel = ImageVector.Builder(
            name = "Pinwheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.24f, 219.76f)
                lineTo(177.38f, 168.9f)
                arcToRelative(60.19f, 60.19f, 0f, false, false, 6.45f, -1.92f)
                arcToRelative(58f, 58f, 0f, false, false, 34.66f, -74.34f)
                arcToRelative(6f, 6f, 0f, false, false, -7.69f, -3.58f)
                lineTo(161.5f, 107f)
                arcToRelative(60.16f, 60.16f, 0f, false, false, 3.54f, -6.46f)
                arcToRelative(58f, 58f, 0f, false, false, -72.4f, -79f)
                arcToRelative(6f, 6f, 0f, false, false, -3.58f, 7.69f)
                lineTo(107f, 78.52f)
                arcTo(60.16f, 60.16f, 0f, false, false, 100.54f, 75f)
                arcToRelative(58f, 58f, 0f, false, false, -79f, 72.4f)
                arcToRelative(6f, 6f, 0f, false, false, 3.1f, 3.38f)
                arcToRelative(6f, 6f, 0f, false, false, 4.59f, 0.2f)
                lineTo(78.52f, 133f)
                arcTo(58.3f, 58.3f, 0f, false, false, 75f, 139.48f)
                arcTo(58.06f, 58.06f, 0f, false, false, 127.5f, 222f)
                arcToRelative(58.25f, 58.25f, 0f, false, false, 19.88f, -3.53f)
                arcTo(6f, 6f, 0f, false, false, 151f, 210.8f)
                lineTo(133f, 161.5f)
                arcTo(57.8f, 57.8f, 0f, false, false, 162f, 170.45f)
                lineToRelative(57.79f, 57.79f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(102.52f, 31.11f)
                arcToRelative(46f, 46f, 0f, false, true, 31.2f, 85.72f)
                close()
                moveTo(31.11f, 137.5f)
                arcToRelative(46f, 46f, 0f, false, true, 85.72f, -31.2f)
                close()
                moveTo(137.5f, 208.9f)
                arcToRelative(46f, 46f, 0f, false, true, -31.2f, -85.72f)
                close()
                moveToRelative(26.95f, -50.41f)
                arcToRelative(46.07f, 46.07f, 0f, false, true, -41.27f, -24.77f)
                lineToRelative(85.72f, -31.2f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, -44.39f, 56f)
                close()
            }
        }.build()
        return _Pinwheel!!
    }

@Suppress("ObjectPropertyName")
private var _Pinwheel: ImageVector? = null
