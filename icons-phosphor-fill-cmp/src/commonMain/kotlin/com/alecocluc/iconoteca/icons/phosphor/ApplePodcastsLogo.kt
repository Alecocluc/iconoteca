package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ApplePodcastsLogo: ImageVector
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
                moveTo(128f, 144f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 144f)
                close()
                moveToRelative(15.75f, 0f)
                horizontalLineToRelative(-31.5f)
                arcToRelative(20.17f, 20.17f, 0f, false, false, -16f, 7.82f)
                arcToRelative(19.67f, 19.67f, 0f, false, false, -3.58f, 17.05f)
                lineToRelative(12.18f, 48f)
                arcTo(20.17f, 20.17f, 0f, false, false, 124.44f, 232f)
                horizontalLineToRelative(7.12f)
                arcToRelative(20.17f, 20.17f, 0f, false, false, 19.64f, -15.13f)
                lineToRelative(12.18f, -48f)
                arcToRelative(19.67f, 19.67f, 0f, false, false, -3.58f, -17.05f)
                arcTo(20.17f, 20.17f, 0f, false, false, 143.75f, 144f)
                close()
                moveToRelative(38.49f, -2f)
                arcToRelative(8f, 8f, 0f, false, false, 5.75f, 9.74f)
                arcToRelative(8.12f, 8.12f, 0f, false, false, 2f, 0.25f)
                arcToRelative(8f, 8f, 0f, false, false, 7.74f, -6f)
                arcToRelative(72f, 72f, 0f, true, false, -139.46f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 15.49f, -4f)
                arcToRelative(56f, 56f, 0f, true, true, 108.48f, 0f)
                close()
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, false, false, 70.49f, 214.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.09f, -2.23f)
                arcToRelative(8f, 8f, 0f, false, false, -2.24f, -11.09f)
                arcToRelative(88f, 88f, 0f, true, true, 97.31f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8.86f, 13.32f)
                arcTo(104f, 104f, 0f, false, false, 128f, 24f)
                close()
            }
        }.build()
        return _ApplePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ApplePodcastsLogo: ImageVector? = null
