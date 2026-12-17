package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GooglePodcastsLogo: ImageVector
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
                moveTo(134f, 16f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(42f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 176f, 58f)
                close()
                moveTo(128f, 202f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(208f)
                arcTo(6f, 6f, 0f, false, false, 128f, 202f)
                close()
                moveToRelative(0f, -120f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 128f, 82f)
                close()
                moveTo(80f, 58f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 80f, 58f)
                close()
                moveToRelative(96f, 72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(136f)
                arcTo(6f, 6f, 0f, false, false, 176f, 130f)
                close()
                moveTo(32f, 106f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(112f)
                arcTo(6f, 6f, 0f, false, false, 32f, 106f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(160f)
                arcTo(6f, 6f, 0f, false, false, 80f, 154f)
                close()
                moveToRelative(144f, -48f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(112f)
                arcTo(6f, 6f, 0f, false, false, 224f, 106f)
                close()
            }
        }.build()
        return _GooglePodcastsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GooglePodcastsLogo: ImageVector? = null
