package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GooglePodcastsLogo: ImageVector
    get() {
        if (_GooglePodcastsLogo != null) {
            return _GooglePodcastsLogo!!
        }
        _GooglePodcastsLogo = ImageVector.Builder(
            name = "GooglePodcastsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(234.34f, 133.66f)
                lineTo(128f, 240f)
                lineTo(21.66f, 133.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineTo(128f, 16f)
                lineTo(234.34f, 122.34f)
                arcTo(8f, 8f, 0f, false, true, 234.34f, 133.66f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 16f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 176f, 56f)
                close()
                moveTo(128f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(208f)
                arcTo(8f, 8f, 0f, false, false, 128f, 200f)
                close()
                moveToRelative(0f, -120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 128f, 80f)
                close()
                moveTo(80f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 80f, 56f)
                close()
                moveToRelative(96f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(136f)
                arcTo(8f, 8f, 0f, false, false, 176f, 128f)
                close()
                moveTo(32f, 104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(112f)
                arcTo(8f, 8f, 0f, false, false, 32f, 104f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 80f, 152f)
                close()
                moveToRelative(144f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(112f)
                arcTo(8f, 8f, 0f, false, false, 224f, 104f)
                close()
            }
        }.build()
        return _GooglePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePodcastsLogo: ImageVector? = null
