package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FigmaLogo: ImageVector
    get() {
        if (_FigmaLogo != null) {
            return _FigmaLogo!!
        }
        _FigmaLogo = ImageVector.Builder(
            name = "FigmaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 192f, 128f)
                close()
                moveTo(88f, 96f)
                horizontalLineToRelative(40f)
                verticalLineTo(32f)
                horizontalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 64f)
                close()
                moveTo(56f, 196f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(92f)
                arcTo(36f, 36f, 0f, false, false, 56f, 196f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 96f)
                arcToRelative(40f, 40f, 0f, false, false, -24f, -72f)
                horizontalLineTo(88f)
                arcTo(40f, 40f, 0f, false, false, 64f, 96f)
                arcToRelative(40f, 40f, 0f, false, false, 1.37f, 65f)
                arcTo(44f, 44f, 0f, true, false, 136f, 196f)
                verticalLineTo(160f)
                arcToRelative(40f, 40f, 0f, true, false, 48f, -64f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(136f)
                verticalLineTo(40f)
                horizontalLineToRelative(24f)
                arcTo(24f, 24f, 0f, false, true, 184f, 64f)
                close()
                moveTo(64f, 64f)
                arcTo(24f, 24f, 0f, false, true, 88f, 40f)
                horizontalLineToRelative(32f)
                verticalLineTo(88f)
                horizontalLineTo(88f)
                arcTo(24f, 24f, 0f, false, true, 64f, 64f)
                close()
                moveToRelative(24f, 88f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, -48f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(48f)
                horizontalLineTo(88f)
                close()
                moveToRelative(32f, 44f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                horizontalLineToRelative(28f)
                close()
                moveToRelative(40f, -44f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 160f, 152f)
                close()
            }
        }.build()
        return _FigmaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FigmaLogo: ImageVector? = null
