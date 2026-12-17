package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SoundcloudLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 152f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(144f)
                verticalLineTo(48f)
                arcToRelative(72f, 72f, 0f, false, true, 71.64f, 64.73f)
                arcTo(40f, 40f, 0f, false, true, 248f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(48f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 48f, 88f)
                close()
                moveToRelative(32f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 80f, 80f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 112f, 48f)
                close()
                moveToRelative(110.84f, 58.34f)
                arcTo(80f, 80f, 0f, false, false, 144f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(63.76f, 63.76f, 0f, false, true, 63.68f, 57.53f)
                arcToRelative(8f, 8f, 0f, false, false, 6.44f, 7f)
                arcTo(32f, 32f, 0f, false, true, 208f, 184f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(48f, 48f, 0f, false, false, 14.84f, -93.66f)
                close()
            }
        }.build()
        return _SoundcloudLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SoundcloudLogo: ImageVector? = null
