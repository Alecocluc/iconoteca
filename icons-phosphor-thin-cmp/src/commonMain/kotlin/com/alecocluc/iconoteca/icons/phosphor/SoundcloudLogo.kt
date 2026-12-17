package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SoundcloudLogo: ImageVector
    get() {
        if (_SoundcloudLogo != null) {
            return _SoundcloudLogo!!
        }
        _SoundcloudLogo = ImageVector.Builder(
            name = "SoundcloudLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(48f, 92f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 48f, 92f)
                close()
                moveToRelative(32f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 80f, 84f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 112f, 52f)
                close()
                moveToRelative(107.27f, 57.46f)
                arcTo(76f, 76f, 0f, false, false, 144f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(67.75f, 67.75f, 0f, false, true, 67.66f, 61.13f)
                arcToRelative(4f, 4f, 0f, false, false, 3.22f, 3.53f)
                arcTo(36f, 36f, 0f, false, true, 208f, 188f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(44f, 44f, 0f, false, false, 11.27f, -86.54f)
                close()
            }
        }.build()
        return _SoundcloudLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SoundcloudLogo: ImageVector? = null
