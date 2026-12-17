package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Atom: ImageVector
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
                moveTo(211.89f, 162.47f)
                arcTo(195.58f, 195.58f, 0f, false, false, 191.36f, 128f)
                arcToRelative(195.58f, 195.58f, 0f, false, false, 20.53f, -34.47f)
                curveToRelative(10.38f, -23.06f, 10.81f, -41f, 1.21f, -50.63f)
                reflectiveCurveToRelative(-27.57f, -9.17f, -50.63f, 1.21f)
                arcTo(195.58f, 195.58f, 0f, false, false, 128f, 64.64f)
                arcTo(195.58f, 195.58f, 0f, false, false, 93.53f, 44.11f)
                curveTo(70.47f, 33.73f, 52.49f, 33.3f, 42.9f, 42.9f)
                reflectiveCurveToRelative(-9.17f, 27.57f, 1.21f, 50.63f)
                arcTo(195.58f, 195.58f, 0f, false, false, 64.64f, 128f)
                arcToRelative(195.58f, 195.58f, 0f, false, false, -20.53f, 34.47f)
                curveToRelative(-10.38f, 23.06f, -10.81f, 41f, -1.21f, 50.63f)
                horizontalLineToRelative(0f)
                curveTo(47.5f, 217.7f, 54f, 220f, 62.12f, 220f)
                curveToRelative(8.78f, 0f, 19.41f, -2.71f, 31.41f, -8.11f)
                arcTo(195.58f, 195.58f, 0f, false, false, 128f, 191.36f)
                arcToRelative(195.58f, 195.58f, 0f, false, false, 34.47f, 20.53f)
                curveToRelative(12f, 5.4f, 22.63f, 8.11f, 31.41f, 8.11f)
                curveToRelative(8.09f, 0f, 14.62f, -2.3f, 19.22f, -6.9f)
                horizontalLineToRelative(0f)
                curveTo(222.7f, 203.51f, 222.27f, 185.53f, 211.89f, 162.47f)
                close()
                moveTo(207.45f, 48.55f)
                curveToRelative(10.27f, 10.28f, 3.14f, 39.05f, -21.1f, 72.84f)
                arcTo(301f, 301f, 0f, false, false, 162f, 94f)
                arcToRelative(301f, 301f, 0f, false, false, -27.43f, -24.31f)
                curveTo(168.4f, 45.4f, 197.17f, 38.27f, 207.45f, 48.55f)
                close()
                moveToRelative(-26f, 79.45f)
                arcToRelative(293.16f, 293.16f, 0f, false, true, -25f, 28.38f)
                arcToRelative(291.82f, 291.82f, 0f, false, true, -28.38f, 25f)
                arcToRelative(291.82f, 291.82f, 0f, false, true, -28.38f, -25f)
                arcToRelative(293.16f, 293.16f, 0f, false, true, -25f, -28.38f)
                arcTo(302.36f, 302.36f, 0f, false, true, 128f, 74.58f)
                arcToRelative(295.83f, 295.83f, 0f, false, true, 28.37f, 25f)
                arcTo(293.16f, 293.16f, 0f, false, true, 181.41f, 128f)
                close()
                moveTo(48.55f, 48.55f)
                curveToRelative(3.05f, -3f, 7.71f, -4.55f, 13.64f, -4.55f)
                curveToRelative(14.11f, 0f, 35.41f, 8.59f, 59.19f, 25.65f)
                arcToRelative(304.89f, 304.89f, 0f, false, false, -51.73f, 51.74f)
                curveTo(45.41f, 87.6f, 38.28f, 58.83f, 48.55f, 48.55f)
                close()
                moveToRelative(0f, 158.9f)
                curveToRelative(-10.27f, -10.28f, -3.14f, -39f, 21.1f, -72.84f)
                arcTo(301f, 301f, 0f, false, false, 94f, 162f)
                arcToRelative(301f, 301f, 0f, false, false, 27.43f, 24.31f)
                curveTo(87.6f, 210.59f, 58.83f, 217.72f, 48.55f, 207.45f)
                close()
                moveToRelative(158.9f, 0f)
                curveToRelative(-10.28f, 10.27f, -39f, 3.14f, -72.84f, -21.1f)
                arcTo(301f, 301f, 0f, false, false, 162f, 162f)
                arcToRelative(301f, 301f, 0f, false, false, 24.31f, -27.43f)
                curveTo(210.59f, 168.4f, 217.72f, 197.17f, 207.45f, 207.45f)
                close()
                moveTo(136f, 128f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 128f)
                close()
            }
        }.build()
        return _Atom!!
    }

@Suppress("ObjectPropertyName")
private var _Atom: ImageVector? = null
