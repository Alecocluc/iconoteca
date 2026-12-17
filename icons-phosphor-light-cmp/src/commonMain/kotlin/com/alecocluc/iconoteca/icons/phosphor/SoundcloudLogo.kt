package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SoundcloudLogo: ImageVector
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
                moveTo(22f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(48f, 90f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 48f, 90f)
                close()
                moveToRelative(32f, -8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 80f, 82f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 112f, 50f)
                close()
                moveToRelative(109.06f, 57.88f)
                arcTo(78f, 78f, 0f, false, false, 144f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(65.75f, 65.75f, 0f, false, true, 65.67f, 59.33f)
                arcToRelative(6f, 6f, 0f, false, false, 4.83f, 5.29f)
                arcTo(34f, 34f, 0f, false, true, 208f, 186f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(46f, 46f, 0f, false, false, 13.06f, -90.12f)
                close()
            }
        }.build()
        return _SoundcloudLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SoundcloudLogo: ImageVector? = null
