package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SoundcloudLogo: ImageVector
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
                moveTo(32f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(60f, 84f)
                arcTo(12f, 12f, 0f, false, false, 48f, 96f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 60f, 84f)
                close()
                moveToRelative(40f, -40f)
                arcTo(12f, 12f, 0f, false, false, 88f, 56f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 100f, 44f)
                close()
                moveToRelative(122.34f, 59.33f)
                arcTo(84f, 84f, 0f, false, false, 140f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(59.78f, 59.78f, 0f, false, true, 59.7f, 53.93f)
                arcToRelative(12f, 12f, 0f, false, false, 9.66f, 10.58f)
                arcTo(28f, 28f, 0f, false, true, 204f, 180f)
                horizontalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(52f, 52f, 0f, false, false, 18.34f, -100.67f)
                close()
            }
        }.build()
        return _SoundcloudLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SoundcloudLogo: ImageVector? = null
