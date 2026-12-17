package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MetaLogo: ImageVector
    get() {
        if (_MetaLogo != null) {
            return _MetaLogo!!
        }
        _MetaLogo = ImageVector.Builder(
            name = "MetaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128.49f, 114.6f)
                lineToRelative(-18.71f, 32.75f)
                curveTo(93.88f, 175.86f, 77.52f, 200f, 58.56f, 200f)
                curveTo(-3.16f, 200f, 27.7f, 56f, 74f, 56f)
                curveTo(94.25f, 56f, 111.56f, 83.58f, 128.49f, 114.6f)
                close()
                moveTo(182f, 56f)
                curveToRelative(-12.62f, 0f, -24.1f, 10.7f, -35f, 26.27f)
                lineTo(128.49f, 114.6f)
                curveToRelative(21.76f, 39.86f, 42.91f, 85.4f, 68.95f, 85.4f)
                curveTo(259.16f, 200f, 228.3f, 56f, 182f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 149.31f)
                curveToRelative(0f, 16.11f, -3.17f, 29.89f, -9.17f, 39.84f)
                curveToRelative(-7.43f, 12.33f, -19f, 18.85f, -33.39f, 18.85f)
                curveToRelative(-27.94f, 0f, -47.78f, -37f, -68.78f, -76.22f)
                curveTo(111.64f, 100f, 92.35f, 64f, 74f, 64f)
                curveToRelative(-9.38f, 0f, -19.94f, 10f, -28.25f, 26.67f)
                arcTo(138.18f, 138.18f, 0f, false, false, 32f, 149.31f)
                curveToRelative(0f, 13.2f, 2.38f, 24.12f, 6.88f, 31.58f)
                reflectiveCurveTo(49.82f, 192f, 58.56f, 192f)
                curveToRelative(15.12f, 0f, 30.85f, -24.54f, 44.23f, -48.55f)
                arcToRelative(8f, 8f, 0f, false, true, 14f, 7.8f)
                curveTo(101.46f, 178.71f, 83.07f, 208f, 58.56f, 208f)
                curveToRelative(-14.41f, 0f, -26f, -6.52f, -33.39f, -18.85f)
                curveToRelative(-6f, -10f, -9.17f, -23.73f, -9.17f, -39.84f)
                arcTo(154.81f, 154.81f, 0f, false, true, 31.42f, 83.54f)
                curveTo(42.82f, 60.62f, 57.94f, 48f, 74f, 48f)
                curveToRelative(27.94f, 0f, 47.77f, 37f, 68.78f, 76.22f)
                curveTo(159.79f, 156f, 179.08f, 192f, 197.44f, 192f)
                curveToRelative(8.74f, 0f, 15.18f, -3.63f, 19.68f, -11.11f)
                reflectiveCurveTo(224f, 162.51f, 224f, 149.31f)
                arcToRelative(138.18f, 138.18f, 0f, false, false, -13.74f, -58.64f)
                curveTo(202f, 74f, 191.39f, 64f, 182f, 64f)
                curveToRelative(-8.36f, 0f, -17.68f, 7.48f, -28.51f, 22.88f)
                arcToRelative(8f, 8f, 0f, true, true, -13.08f, -9.21f)
                curveToRelative(9f, -12.74f, 23f, -29.67f, 41.59f, -29.67f)
                curveToRelative(16.05f, 0f, 31.17f, 12.62f, 42.57f, 35.54f)
                arcTo(154.81f, 154.81f, 0f, false, true, 240f, 149.31f)
                close()
            }
        }.build()
        return _MetaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MetaLogo: ImageVector? = null
