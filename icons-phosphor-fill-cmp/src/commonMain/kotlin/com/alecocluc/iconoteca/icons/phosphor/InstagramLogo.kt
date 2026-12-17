package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.InstagramLogo: ImageVector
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
                moveTo(176f, 24f)
                horizontalLineTo(80f)
                arcTo(56.06f, 56.06f, 0f, false, false, 24f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, 56f)
                horizontalLineToRelative(96f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, 56f, -56f)
                verticalLineTo(80f)
                arcTo(56.06f, 56.06f, 0f, false, false, 176f, 24f)
                close()
                moveTo(128f, 176f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, -48f)
                arcTo(48.05f, 48.05f, 0f, false, true, 128f, 176f)
                close()
                moveToRelative(60f, -96f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 80f)
                close()
                moveToRelative(-28f, 48f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 128f)
                close()
            }
        }.build()
        return _InstagramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _InstagramLogo: ImageVector? = null
