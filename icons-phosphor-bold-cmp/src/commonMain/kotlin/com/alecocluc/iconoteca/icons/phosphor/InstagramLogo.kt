package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.InstagramLogo: ImageVector
    get() {
        if (_InstagramLogo != null) {
            return _InstagramLogo!!
        }
        _InstagramLogo = ImageVector.Builder(
            name = "InstagramLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 80f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 152f)
                close()
                moveTo(176f, 20f)
                horizontalLineTo(80f)
                arcTo(60.07f, 60.07f, 0f, false, false, 20f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, 60f)
                horizontalLineToRelative(96f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, -60f)
                verticalLineTo(80f)
                arcTo(60.07f, 60.07f, 0f, false, false, 176f, 20f)
                close()
                moveToRelative(36f, 156f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                horizontalLineTo(80f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(80f)
                arcTo(36f, 36f, 0f, false, true, 80f, 44f)
                horizontalLineToRelative(96f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                close()
                moveTo(196f, 76f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 196f, 76f)
                close()
            }
        }.build()
        return _InstagramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _InstagramLogo: ImageVector? = null
