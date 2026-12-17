package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Globe: ImageVector
    get() {
        if (_Globe != null) {
            return _Globe!!
        }
        _Globe = ImageVector.Builder(
            name = "Globe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(87.64f, 128f)
                horizontalLineTo(169.49f)
                arcToRelative(157.43f, 157.43f, 0f, false, false, 0f, -56f)
                horizontalLineToRelative(46.15f)
                arcToRelative(92.09f, 92.09f, 0f, false, true, 0f, 56f)
                close()
                moveTo(128f, 220f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, -2.78f, -1.23f)
                curveToRelative(-13.65f, -14.7f, -23.52f, -33.72f, -28.81f, -54.77f)
                horizontalLineToRelative(63.18f)
                curveToRelative(-5.29f, 21.05f, -15.16f, 40.07f, -28.81f, 54.77f)
                arcTo(3.76f, 3.76f, 0f, false, true, 128f, 220f)
                close()
                moveTo(94.65f, 156f)
                arcToRelative(149.25f, 149.25f, 0f, false, true, 0f, -56f)
                horizontalLineToRelative(66.7f)
                arcToRelative(149.25f, 149.25f, 0f, false, true, 0f, 56f)
                close()
                moveTo(128f, 36f)
                arcToRelative(3.76f, 3.76f, 0f, false, true, 2.78f, 1.23f)
                curveTo(144.43f, 51.93f, 154.3f, 71f, 159.59f, 92f)
                horizontalLineTo(96.41f)
                curveToRelative(5.29f, -21f, 15.16f, -40.07f, 28.81f, -54.77f)
                arcTo(3.76f, 3.76f, 0f, false, true, 128f, 36f)
                close()
                moveToRelative(84.66f, 56f)
                horizontalLineTo(167.81f)
                curveToRelative(-4.91f, -20.73f, -14f, -39.72f, -26.66f, -55.06f)
                arcTo(92.3f, 92.3f, 0f, false, true, 212.66f, 92f)
                close()
                moveTo(114.85f, 36.94f)
                curveTo(102.22f, 52.28f, 93.1f, 71.27f, 88.19f, 92f)
                horizontalLineTo(43.34f)
                arcTo(92.3f, 92.3f, 0f, false, true, 114.85f, 36.94f)
                close()
                moveTo(40.36f, 100f)
                horizontalLineTo(86.51f)
                arcToRelative(157.43f, 157.43f, 0f, false, false, 0f, 56f)
                horizontalLineTo(40.36f)
                arcToRelative(92.09f, 92.09f, 0f, false, true, 0f, -56f)
                close()
                moveToRelative(3f, 64f)
                horizontalLineTo(88.19f)
                curveToRelative(4.91f, 20.73f, 14f, 39.72f, 26.66f, 55.06f)
                arcTo(92.3f, 92.3f, 0f, false, true, 43.34f, 164f)
                close()
                moveToRelative(97.81f, 55.06f)
                curveToRelative(12.63f, -15.34f, 21.75f, -34.33f, 26.66f, -55.06f)
                horizontalLineToRelative(44.85f)
                arcTo(92.3f, 92.3f, 0f, false, true, 141.15f, 219.06f)
                close()
            }
        }.build()
        return _Globe!!
    }

@Suppress("ObjectPropertyName")
private var _Globe: ImageVector? = null
