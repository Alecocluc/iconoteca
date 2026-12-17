package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Recycle: ImageVector
    get() {
        if (_Recycle != null) {
            return _Recycle!!
        }
        _Recycle = ImageVector.Builder(
            name = "Recycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(94f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(22f, 22f, 0f, false, true, -19f, -33f)
                lineToRelative(36.71f, -63.44f)
                lineToRelative(-18.76f, 5f)
                arcToRelative(6f, 6f, 0f, false, true, -3.1f, -11.6f)
                lineToRelative(32.77f, -8.77f)
                arcTo(6f, 6f, 0f, false, true, 76f, 106.45f)
                lineToRelative(8.8f, 32.76f)
                arcToRelative(6f, 6f, 0f, false, true, -4.24f, 7.35f)
                arcToRelative(6.09f, 6.09f, 0f, false, true, -1.56f, 0.21f)
                arcToRelative(6f, 6f, 0f, false, true, -5.79f, -4.45f)
                lineToRelative(-5f, -18.8f)
                lineTo(31.38f, 187f)
                arcTo(10f, 10f, 0f, false, false, 40f, 202f)
                horizontalLineTo(88f)
                arcTo(6f, 6f, 0f, false, true, 94f, 208f)
                close()
                moveToRelative(141f, -27f)
                lineToRelative(-23.14f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -10.38f, 6f)
                lineToRelative(23.14f, 40f)
                arcTo(10f, 10f, 0f, false, true, 216f, 202f)
                horizontalLineTo(142.48f)
                lineToRelative(13.76f, -13.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(24f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(142.48f, 214f)
                horizontalLineTo(216f)
                arcToRelative(22f, 22f, 0f, false, false, 19f, -33f)
                close()
                moveTo(136.65f, 35f)
                lineToRelative(36.72f, 63.44f)
                lineToRelative(-18.76f, -5f)
                arcTo(6f, 6f, 0f, false, false, 151.5f, 105f)
                lineToRelative(32.78f, 8.79f)
                arcToRelative(6f, 6f, 0f, false, false, 7.34f, -4.25f)
                lineToRelative(8.79f, -32.78f)
                arcToRelative(6f, 6f, 0f, true, false, -11.58f, -3.11f)
                lineToRelative(-5.05f, 18.82f)
                lineTo(147f, 29f)
                arcTo(22f, 22f, 0f, false, false, 109f, 29f)
                lineTo(85.8f, 69f)
                arcToRelative(6f, 6f, 0f, false, false, 10.39f, 6f)
                lineToRelative(23.16f, -40f)
                arcToRelative(10f, 10f, 0f, false, true, 17.3f, 0f)
                close()
            }
        }.build()
        return _Recycle!!
    }

@Suppress("ObjectPropertyName")
private var _Recycle: ImageVector? = null
