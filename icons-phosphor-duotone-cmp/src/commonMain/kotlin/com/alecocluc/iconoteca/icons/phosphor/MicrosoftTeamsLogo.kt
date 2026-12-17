package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MicrosoftTeamsLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(144f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcTo(8f, 8f, 0f, false, true, 144f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 152f)
                verticalLineTo(112f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(232f, 92.74f)
                verticalLineTo(152f)
                arcToRelative(40f, 40f, 0f, false, true, -36.63f, 39.85f)
                arcToRelative(64f, 64f, 0f, false, true, -118.7f, 0.15f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 40f, 64f)
                horizontalLineTo(96.81f)
                arcToRelative(40f, 40f, 0f, false, true, 73.31f, -28.85f)
                arcTo(32f, 32f, 0f, false, true, 211.69f, 80f)
                horizontalLineToRelative(7.57f)
                arcTo(12.76f, 12.76f, 0f, false, true, 232f, 92.74f)
                close()
                moveTo(175.6f, 50.4f)
                arcTo(39.89f, 39.89f, 0f, false, true, 168f, 80f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, true, false, -8.4f, -29.6f)
                close()
                moveTo(113.38f, 64f)
                horizontalLineTo(136f)
                arcToRelative(16f, 16f, 0f, false, true, 15.07f, 10.68f)
                arcTo(24f, 24f, 0f, true, false, 113.38f, 64f)
                close()
                moveTo(40f, 176f)
                horizontalLineToRelative(96f)
                verticalLineTo(80f)
                horizontalLineTo(40f)
                close()
                moveToRelative(144f, -8f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(94.44f)
                arcTo(48f, 48f, 0f, false, false, 184f, 168f)
                close()
                moveToRelative(32f, -72f)
                horizontalLineTo(200f)
                verticalLineToRelative(72f)
                arcToRelative(62.76f, 62.76f, 0f, false, true, -0.36f, 6.75f)
                arcTo(24f, 24f, 0f, false, false, 216f, 152f)
                close()
            }
        }.build()
        return _MicrosoftTeamsLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftTeamsLogo: ImageVector? = null
