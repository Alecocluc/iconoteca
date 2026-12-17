package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ApplePodcastsLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 120f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 104f, 120f)
                close()
                moveToRelative(39.75f, 24f)
                horizontalLineToRelative(-31.5f)
                arcToRelative(16.06f, 16.06f, 0f, false, false, -15.76f, 19.88f)
                lineToRelative(12.19f, 48f)
                arcTo(16.2f, 16.2f, 0f, false, false, 124.44f, 224f)
                horizontalLineToRelative(7.12f)
                arcToRelative(16.2f, 16.2f, 0f, false, false, 15.76f, -12.12f)
                lineToRelative(12.19f, -48f)
                arcTo(16.06f, 16.06f, 0f, false, false, 143.75f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(154.2f, 138.33f)
                arcToRelative(32f, 32f, 0f, true, false, -52.4f, 0f)
                arcToRelative(24.18f, 24.18f, 0f, false, false, -8.76f, 7f)
                arcToRelative(23.68f, 23.68f, 0f, false, false, -4.3f, 20.49f)
                lineToRelative(12.18f, 48f)
                arcTo(24.18f, 24.18f, 0f, false, false, 124.44f, 232f)
                horizontalLineToRelative(7.12f)
                arcToRelative(24.18f, 24.18f, 0f, false, false, 23.52f, -18.15f)
                lineToRelative(12.18f, -48f)
                arcToRelative(23.68f, 23.68f, 0f, false, false, -4.3f, -20.49f)
                arcTo(24.18f, 24.18f, 0f, false, false, 154.2f, 138.33f)
                close()
                moveTo(128f, 104f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 104f)
                close()
                moveToRelative(23.75f, 57.91f)
                lineToRelative(-12.18f, 48f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, -8f, 6.09f)
                horizontalLineToRelative(-7.12f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, -8f, -6.09f)
                lineToRelative(-12.18f, -48f)
                arcToRelative(7.71f, 7.71f, 0f, false, true, 1.42f, -6.73f)
                arcToRelative(8.26f, 8.26f, 0f, false, true, 6.58f, -3.18f)
                horizontalLineToRelative(31.5f)
                arcToRelative(8.26f, 8.26f, 0f, false, true, 6.58f, 3.18f)
                arcTo(7.71f, 7.71f, 0f, false, true, 151.75f, 161.91f)
                close()
                moveTo(72f, 128f)
                arcToRelative(56.27f, 56.27f, 0f, false, false, 1.76f, 14f)
                arcToRelative(8f, 8f, 0f, true, true, -15.49f, 4f)
                arcToRelative(72f, 72f, 0f, true, true, 139.46f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -7.74f, 6f)
                arcToRelative(8.12f, 8.12f, 0f, false, true, -2f, -0.25f)
                arcToRelative(8f, 8f, 0f, false, true, -5.75f, -9.74f)
                arcTo(56f, 56f, 0f, true, false, 72f, 128f)
                close()
                moveToRelative(160f, 0f)
                arcToRelative(103.86f, 103.86f, 0f, false, true, -46.49f, 86.66f)
                arcToRelative(8f, 8f, 0f, false, true, -8.86f, -13.32f)
                arcToRelative(88f, 88f, 0f, true, false, -97.31f, 0f)
                arcTo(8f, 8f, 0f, false, true, 74.91f, 216f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, -4.42f, -1.34f)
                arcTo(104f, 104f, 0f, true, true, 232f, 128f)
                close()
            }
        }.build()
        return _ApplePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ApplePodcastsLogo: ImageVector? = null
