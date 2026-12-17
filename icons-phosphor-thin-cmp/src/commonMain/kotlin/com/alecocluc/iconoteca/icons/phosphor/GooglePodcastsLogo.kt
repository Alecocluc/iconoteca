package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GooglePodcastsLogo: ImageVector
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
            ) {
                moveTo(132f, 16f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(44f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 176f, 60f)
                close()
                moveTo(128f, 204f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(208f)
                arcTo(4f, 4f, 0f, false, false, 128f, 204f)
                close()
                moveToRelative(0f, -120f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 128f, 84f)
                close()
                moveTo(80f, 60f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 80f, 60f)
                close()
                moveToRelative(96f, 72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(136f)
                arcTo(4f, 4f, 0f, false, false, 176f, 132f)
                close()
                moveTo(32f, 108f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(112f)
                arcTo(4f, 4f, 0f, false, false, 32f, 108f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(160f)
                arcTo(4f, 4f, 0f, false, false, 80f, 156f)
                close()
                moveToRelative(144f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(112f)
                arcTo(4f, 4f, 0f, false, false, 224f, 108f)
                close()
            }
        }.build()
        return _GooglePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePodcastsLogo: ImageVector? = null
