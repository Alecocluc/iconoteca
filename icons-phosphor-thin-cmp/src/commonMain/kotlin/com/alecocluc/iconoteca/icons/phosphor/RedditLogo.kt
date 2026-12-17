package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.RedditLogo: ImageVector
    get() {
        if (_RedditLogo != null) {
            return _RedditLogo!!
        }
        _RedditLogo = ImageVector.Builder(
            name = "RedditLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 104f)
                arcToRelative(28f, 28f, 0f, false, false, -48.3f, -19.28f)
                curveToRelative(-17.9f, -10.11f, -40f, -15.94f, -63f, -16.65f)
                lineToRelative(6.59f, -39.52f)
                lineTo(164f, 32.36f)
                arcToRelative(20f, 20f, 0f, true, false, 1.46f, -7.87f)
                lineToRelative(-28.87f, -4.44f)
                arcToRelative(4f, 4f, 0f, false, false, -4.56f, 3.29f)
                lineTo(124.6f, 68.05f)
                curveToRelative(-23.48f, 0.52f, -46.06f, 6.36f, -64.3f, 16.67f)
                arcTo(28f, 28f, 0f, true, false, 23f, 126.21f)
                arcTo(55.14f, 55.14f, 0f, false, false, 20f, 144f)
                curveToRelative(0f, 20.58f, 11.43f, 39.83f, 32.18f, 54.2f)
                curveTo(72.49f, 212.26f, 99.42f, 220f, 128f, 220f)
                reflectiveCurveToRelative(55.51f, -7.74f, 75.82f, -21.8f)
                curveTo(224.57f, 183.83f, 236f, 164.58f, 236f, 144f)
                arcToRelative(55.14f, 55.14f, 0f, false, false, -3f, -17.79f)
                arcTo(28.14f, 28.14f, 0f, false, false, 244f, 104f)
                close()
                moveTo(184f, 20f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 184f, 20f)
                close()
                moveToRelative(40.53f, 106.25f)
                arcTo(47.69f, 47.69f, 0f, false, true, 228f, 144f)
                curveToRelative(0f, 37.5f, -44.86f, 68f, -100f, 68f)
                reflectiveCurveTo(28f, 181.5f, 28f, 144f)
                arcToRelative(47.71f, 47.71f, 0f, false, true, 3.45f, -17.72f)
                arcToRelative(4f, 4f, 0f, false, false, -1.62f, -5f)
                arcToRelative(20f, 20f, 0f, true, true, 26.35f, -29f)
                arcToRelative(4f, 4f, 0f, false, false, 5.19f, 1.13f)
                lineToRelative(0.25f, -0.16f)
                curveTo(80f, 82.11f, 103.51f, 76f, 128f, 76f)
                horizontalLineToRelative(0f)
                curveToRelative(24.48f, 0f, 48f, 6.11f, 66.37f, 17.21f)
                lineToRelative(0.25f, 0.16f)
                arcToRelative(4f, 4f, 0f, false, false, 5.19f, -1.13f)
                arcToRelative(20f, 20f, 0f, true, true, 26.35f, 29f)
                arcTo(4f, 4f, 0f, false, false, 224.53f, 126.25f)
                close()
                moveToRelative(-61f, 47.88f)
                arcToRelative(4f, 4f, 0f, false, true, -1.65f, 5.4f)
                arcToRelative(72.22f, 72.22f, 0f, false, true, -67.76f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 3.76f, -7.06f)
                arcToRelative(64.23f, 64.23f, 0f, false, false, 60.24f, 0f)
                arcTo(4f, 4f, 0f, false, true, 163.53f, 174.13f)
                close()
                moveTo(88f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 88f, 140f)
                close()
                moveToRelative(92f, -12f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 180f, 128f)
                close()
            }
        }.build()
        return _RedditLogo!!
    }

@Suppress("ObjectPropertyName")
private var _RedditLogo: ImageVector? = null
