package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ApplePodcastsLogo: ImageVector
    get() {
        if (_ApplePodcastsLogo != null) {
            return _ApplePodcastsLogo!!
        }
        _ApplePodcastsLogo = ImageVector.Builder(
            name = "ApplePodcastsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(147.26f, 140.3f)
                arcToRelative(28f, 28f, 0f, true, false, -38.52f, 0f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -12.54f, 7.52f)
                arcToRelative(19.67f, 19.67f, 0f, false, false, -3.58f, 17.05f)
                lineToRelative(12.18f, 48f)
                arcTo(20.17f, 20.17f, 0f, false, false, 124.44f, 228f)
                horizontalLineToRelative(7.12f)
                arcToRelative(20.17f, 20.17f, 0f, false, false, 19.64f, -15.13f)
                lineToRelative(12.18f, -48f)
                arcToRelative(19.67f, 19.67f, 0f, false, false, -3.58f, -17.05f)
                arcTo(20.12f, 20.12f, 0f, false, false, 147.26f, 140.3f)
                close()
                moveTo(108f, 120f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 120f)
                close()
                moveToRelative(47.63f, 42.9f)
                lineToRelative(-12.18f, 48f)
                arcToRelative(12.19f, 12.19f, 0f, false, true, -11.89f, 9.1f)
                horizontalLineToRelative(-7.12f)
                arcToRelative(12.19f, 12.19f, 0f, false, true, -11.89f, -9.1f)
                lineToRelative(-12.18f, -48f)
                arcToRelative(11.76f, 11.76f, 0f, false, true, 2.14f, -10.17f)
                arcToRelative(12.24f, 12.24f, 0f, false, true, 9.74f, -4.73f)
                horizontalLineToRelative(31.5f)
                arcToRelative(12.24f, 12.24f, 0f, false, true, 9.74f, 4.73f)
                arcTo(11.76f, 11.76f, 0f, false, true, 155.63f, 162.9f)
                close()
                moveTo(188f, 128f)
                arcTo(60f, 60f, 0f, true, false, 69.89f, 143f)
                arcToRelative(4f, 4f, 0f, false, true, -7.75f, 2f)
                arcToRelative(68f, 68f, 0f, true, true, 131.72f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -3.87f, 3f)
                arcToRelative(3.81f, 3.81f, 0f, false, true, -1f, -0.13f)
                arcToRelative(4f, 4f, 0f, false, true, -2.88f, -4.87f)
                arcTo(60.4f, 60.4f, 0f, false, false, 188f, 128f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(99.87f, 99.87f, 0f, false, true, -44.7f, 83.33f)
                arcToRelative(4f, 4f, 0f, true, true, -4.43f, -6.66f)
                arcToRelative(92f, 92f, 0f, true, false, -101.74f, 0f)
                arcToRelative(4f, 4f, 0f, true, true, -4.43f, 6.66f)
                arcTo(100f, 100f, 0f, true, true, 228f, 128f)
                close()
            }
        }.build()
        return _ApplePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ApplePodcastsLogo: ImageVector? = null
