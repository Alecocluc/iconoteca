package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ApplePodcastsLogo: ImageVector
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
                moveTo(161.36f, 130f)
                arcToRelative(40f, 40f, 0f, true, false, -66.72f, 0f)
                arcToRelative(28.35f, 28.35f, 0f, false, false, -4.52f, 4.51f)
                arcToRelative(27.86f, 27.86f, 0f, false, false, -5.42f, 23.67f)
                lineToRelative(12.75f, 56f)
                arcTo(27.87f, 27.87f, 0f, false, false, 124.77f, 236f)
                horizontalLineToRelative(6.46f)
                arcToRelative(27.87f, 27.87f, 0f, false, false, 27.32f, -21.79f)
                lineToRelative(12.75f, -56f)
                arcToRelative(27.86f, 27.86f, 0f, false, false, -5.42f, -23.67f)
                arcTo(28.35f, 28.35f, 0f, false, false, 161.36f, 130f)
                close()
                moveTo(128f, 92f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 92f)
                close()
                moveToRelative(19.89f, 60.88f)
                lineToRelative(-12.74f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -3.92f, 3.12f)
                horizontalLineToRelative(-6.46f)
                arcToRelative(4f, 4f, 0f, false, true, -3.92f, -3.12f)
                lineToRelative(-12.74f, -56f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, 0.77f, -3.37f)
                arcTo(4f, 4f, 0f, false, true, 112f, 148f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 3.15f, 1.51f)
                arcTo(3.92f, 3.92f, 0f, false, true, 147.89f, 152.88f)
                close()
                moveTo(236f, 128f)
                arcToRelative(107.25f, 107.25f, 0f, false, true, -31.77f, 76.5f)
                arcToRelative(12f, 12f, 0f, false, true, -16.94f, -17f)
                arcToRelative(84f, 84f, 0f, true, false, -118.58f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -16.94f, 17f)
                arcTo(108f, 108f, 0f, true, true, 236f, 128f)
                close()
            }
        }.build()
        return _ApplePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ApplePodcastsLogo: ImageVector? = null
