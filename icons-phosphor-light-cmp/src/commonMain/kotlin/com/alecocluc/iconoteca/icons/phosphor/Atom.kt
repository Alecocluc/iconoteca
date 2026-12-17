package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Atom: ImageVector
    get() {
        if (_Atom != null) {
            return _Atom!!
        }
        _Atom = ImageVector.Builder(
            name = "Atom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(193.83f, 128f)
                arcToRelative(195.73f, 195.73f, 0f, false, false, 19.9f, -33.65f)
                curveToRelative(10.74f, -23.88f, 11f, -42.66f, 0.8f, -52.88f)
                reflectiveCurveToRelative(-29f, -9.94f, -52.88f, 0.8f)
                arcTo(195.73f, 195.73f, 0f, false, false, 128f, 62.17f)
                arcToRelative(195.73f, 195.73f, 0f, false, false, -33.65f, -19.9f)
                curveToRelative(-23.88f, -10.74f, -42.66f, -11f, -52.88f, -0.8f)
                reflectiveCurveToRelative(-9.94f, 29f, 0.8f, 52.88f)
                arcTo(195.73f, 195.73f, 0f, false, false, 62.17f, 128f)
                arcToRelative(195.73f, 195.73f, 0f, false, false, -19.9f, 33.65f)
                curveToRelative(-10.74f, 23.88f, -11f, 42.66f, -0.8f, 52.88f)
                horizontalLineToRelative(0f)
                curveToRelative(5f, 5f, 12f, 7.47f, 20.63f, 7.47f)
                curveToRelative(9.1f, 0f, 20f, -2.76f, 32.25f, -8.27f)
                arcTo(195.73f, 195.73f, 0f, false, false, 128f, 193.83f)
                arcToRelative(195.73f, 195.73f, 0f, false, false, 33.65f, 19.9f)
                curveTo(173.9f, 219.24f, 184.8f, 222f, 193.9f, 222f)
                curveToRelative(8.64f, 0f, 15.65f, -2.49f, 20.63f, -7.47f)
                horizontalLineToRelative(0f)
                curveToRelative(10.23f, -10.22f, 9.94f, -29f, -0.8f, -52.88f)
                arcTo(195.73f, 195.73f, 0f, false, false, 193.83f, 128f)
                close()
                moveTo(206f, 50f)
                curveToRelative(9.28f, 9.28f, 2.36f, 36.29f, -19.8f, 68f)
                arcToRelative(306.2f, 306.2f, 0f, false, false, -22.78f, -25.45f)
                arcTo(306.2f, 306.2f, 0f, false, false, 138f, 69.76f)
                curveTo(169.75f, 47.61f, 196.77f, 40.68f, 206f, 50f)
                close()
                moveToRelative(-27.19f, 78f)
                arcTo(289.17f, 289.17f, 0f, false, true, 155f, 155f)
                arcToRelative(289.17f, 289.17f, 0f, false, true, -27f, 23.88f)
                arcTo(289.17f, 289.17f, 0f, false, true, 101f, 155f)
                arcToRelative(290.62f, 290.62f, 0f, false, true, -23.88f, -27f)
                arcTo(297.06f, 297.06f, 0f, false, true, 128f, 77.14f)
                arcTo(290.74f, 290.74f, 0f, false, true, 155f, 101f)
                arcTo(289.17f, 289.17f, 0f, false, true, 178.85f, 128f)
                close()
                moveTo(50f, 50f)
                curveToRelative(2.68f, -2.69f, 6.84f, -4f, 12.17f, -4f)
                curveToRelative(13.11f, 0f, 33.3f, 8f, 55.87f, 23.81f)
                arcTo(302.94f, 302.94f, 0f, false, false, 92.54f, 92.54f)
                arcTo(306.2f, 306.2f, 0f, false, false, 69.76f, 118f)
                curveTo(47.6f, 86.25f, 40.68f, 59.24f, 50f, 50f)
                close()
                moveTo(50f, 206f)
                horizontalLineToRelative(0f)
                curveToRelative(-9.28f, -9.28f, -2.35f, -36.29f, 19.8f, -68f)
                arcToRelative(306.2f, 306.2f, 0f, false, false, 22.78f, 25.45f)
                arcTo(306.2f, 306.2f, 0f, false, false, 118f, 186.24f)
                curveTo(86.25f, 208.4f, 59.24f, 215.32f, 50f, 206f)
                close()
                moveTo(206f, 206f)
                curveToRelative(-9.28f, 9.28f, -36.29f, 2.35f, -68f, -19.81f)
                arcToRelative(304.26f, 304.26f, 0f, false, false, 25.45f, -22.77f)
                arcTo(306.2f, 306.2f, 0f, false, false, 186.24f, 138f)
                curveTo(208.4f, 169.75f, 215.32f, 196.76f, 206f, 206f)
                close()
                moveToRelative(-68f, -78f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 128f)
                close()
            }
        }.build()
        return _Atom!!
    }

@Suppress("ObjectPropertyName")
private var _Atom: ImageVector? = null
