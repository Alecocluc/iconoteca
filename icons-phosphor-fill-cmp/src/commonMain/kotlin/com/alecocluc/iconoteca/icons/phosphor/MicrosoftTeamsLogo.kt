package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MicrosoftTeamsLogo: ImageVector
    get() {
        if (_MicrosoftTeamsLogo != null) {
            return _MicrosoftTeamsLogo!!
        }
        _MicrosoftTeamsLogo = ImageVector.Builder(
            name = "MicrosoftTeamsLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.26f, 80f)
                horizontalLineToRelative(-7.57f)
                arcTo(31.71f, 31.71f, 0f, false, false, 216f, 64f)
                arcToRelative(32f, 32f, 0f, false, false, -45.88f, -28.85f)
                arcTo(40f, 40f, 0f, false, false, 96.81f, 64f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(76.67f)
                arcToRelative(64f, 64f, 0f, false, false, 118.7f, -0.15f)
                arcTo(40f, 40f, 0f, false, false, 232f, 152f)
                verticalLineTo(92.74f)
                arcTo(12.76f, 12.76f, 0f, false, false, 219.26f, 80f)
                close()
                moveTo(136f, 32f)
                arcToRelative(24f, 24f, 0f, false, true, 15.07f, 42.68f)
                arcTo(16f, 16f, 0f, false, false, 136f, 64f)
                horizontalLineTo(113.38f)
                arcTo(24f, 24f, 0f, false, true, 136f, 32f)
                close()
                moveTo(88f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(112f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                verticalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 88f, 160f)
                close()
                moveToRelative(96f, 8f)
                arcToRelative(48f, 48f, 0f, false, true, -89.56f, 24f)
                horizontalLineTo(136f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(96f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(0f, -88f)
                horizontalLineTo(168f)
                arcToRelative(39.89f, 39.89f, 0f, false, false, 7.6f, -29.6f)
                arcTo(16f, 16f, 0f, true, true, 184f, 80f)
                close()
                moveToRelative(32f, 72f)
                arcToRelative(24f, 24f, 0f, false, true, -16.36f, 22.75f)
                arcTo(62.76f, 62.76f, 0f, false, false, 200f, 168f)
                verticalLineTo(96f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _MicrosoftTeamsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftTeamsLogo: ImageVector? = null
