package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.InstagramLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 32f)
                horizontalLineTo(80f)
                arcTo(48f, 48f, 0f, false, false, 32f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(48f, 48f, 0f, false, false, 48f, 48f)
                horizontalLineToRelative(96f)
                arcToRelative(48f, 48f, 0f, false, false, 48f, -48f)
                verticalLineTo(80f)
                arcTo(48f, 48f, 0f, false, false, 176f, 32f)
                close()
                moveTo(128f, 168f)
                arcToRelative(40f, 40f, 0f, true, true, 40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 128f, 168f)
                close()
            }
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
                moveToRelative(40f, 152f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(80f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                verticalLineTo(80f)
                arcTo(40f, 40f, 0f, false, true, 80f, 40f)
                horizontalLineToRelative(96f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                close()
                moveTo(128f, 80f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcTo(48.05f, 48.05f, 0f, false, false, 128f, 80f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 160f)
                close()
                moveToRelative(64f, -84f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 192f, 76f)
                close()
            }
        }.build()
        return _InstagramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _InstagramLogo: ImageVector? = null
