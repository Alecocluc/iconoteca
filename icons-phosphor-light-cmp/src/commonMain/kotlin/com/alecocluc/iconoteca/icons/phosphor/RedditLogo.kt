package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.RedditLogo: ImageVector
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
                moveTo(246f, 104f)
                arcToRelative(30f, 30f, 0f, false, false, -50.64f, -21.76f)
                curveTo(178f, 72.75f, 157f, 67.17f, 135.05f, 66.18f)
                lineToRelative(5.89f, -35.35f)
                lineToRelative(21.16f, 3.26f)
                arcToRelative(22f, 22f, 0f, true, false, 2.17f, -11.81f)
                lineToRelative(-27.36f, -4.21f)
                arcTo(6f, 6f, 0f, false, false, 130.08f, 23f)
                lineTo(122.9f, 66.09f)
                curveToRelative(-22.64f, 0.74f, -44.41f, 6.38f, -62.26f, 16.15f)
                arcToRelative(30f, 30f, 0f, true, false, -40f, 44.66f)
                arcTo(57.07f, 57.07f, 0f, false, false, 18f, 144f)
                curveToRelative(0f, 21.26f, 11.74f, 41.09f, 33.05f, 55.84f)
                curveTo(71.68f, 214.13f, 99f, 222f, 128f, 222f)
                reflectiveCurveToRelative(56.32f, -7.87f, 76.95f, -22.16f)
                curveTo(226.26f, 185.09f, 238f, 165.26f, 238f, 144f)
                arcToRelative(57.07f, 57.07f, 0f, false, false, -2.63f, -17.1f)
                arcTo(30.16f, 30.16f, 0f, false, false, 246f, 104f)
                close()
                moveTo(184f, 22f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 184f, 22f)
                close()
                moveToRelative(41.15f, 97.51f)
                arcToRelative(6f, 6f, 0f, false, false, -2.46f, 7.51f)
                arcTo(45.65f, 45.65f, 0f, false, true, 226f, 144f)
                curveToRelative(0f, 36.39f, -44f, 66f, -98f, 66f)
                reflectiveCurveToRelative(-98f, -29.61f, -98f, -66f)
                arcToRelative(45.63f, 45.63f, 0f, false, true, 3.3f, -16.94f)
                arcToRelative(6f, 6f, 0f, false, false, -2.45f, -7.55f)
                arcToRelative(18f, 18f, 0f, true, true, 23.71f, -26.1f)
                arcToRelative(6f, 6f, 0f, false, false, 7.79f, 1.7f)
                arcToRelative(3.79f, 3.79f, 0f, false, false, 0.34f, -0.2f)
                curveTo(80.7f, 84f, 103.89f, 78f, 128f, 78f)
                horizontalLineToRelative(0f)
                curveToRelative(24.1f, 0f, 47.28f, 6f, 65.29f, 16.9f)
                lineToRelative(0.16f, 0.11f)
                arcToRelative(6f, 6f, 0f, false, false, 8f, -1.6f)
                arcToRelative(18f, 18f, 0f, true, true, 23.71f, 26.1f)
                close()
                moveTo(165.3f, 173.19f)
                arcToRelative(6f, 6f, 0f, false, true, -2.49f, 8.11f)
                arcToRelative(74.22f, 74.22f, 0f, false, true, -69.62f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 5.62f, -10.6f)
                arcToRelative(62.2f, 62.2f, 0f, false, false, 58.38f, 0f)
                arcTo(6f, 6f, 0f, false, true, 165.3f, 173.19f)
                close()
                moveTo(88f, 142f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 88f, 142f)
                close()
                moveToRelative(94f, -14f)
                arcToRelative(14f, 14f, 0f, true, true, -14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 182f, 128f)
                close()
            }
        }.build()
        return _RedditLogo!!
    }

@Suppress("ObjectPropertyName")
private var _RedditLogo: ImageVector? = null
