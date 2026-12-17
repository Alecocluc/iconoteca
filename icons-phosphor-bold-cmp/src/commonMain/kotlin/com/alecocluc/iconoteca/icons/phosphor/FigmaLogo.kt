package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FigmaLogo: ImageVector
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
            ) {
                moveTo(190.15f, 96f)
                arcTo(44f, 44f, 0f, false, false, 160f, 20f)
                horizontalLineTo(88f)
                arcTo(44f, 44f, 0f, false, false, 57.85f, 96f)
                arcToRelative(43.9f, 43.9f, 0f, false, false, 1.23f, 65.12f)
                arcTo(48f, 48f, 0f, true, false, 140f, 196f)
                verticalLineTo(167.17f)
                arcTo(44f, 44f, 0f, false, false, 190.15f, 96f)
                close()
                moveTo(180f, 64f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(140f)
                verticalLineTo(44f)
                horizontalLineToRelative(20f)
                arcTo(20f, 20f, 0f, false, true, 180f, 64f)
                close()
                moveTo(68f, 64f)
                arcTo(20f, 20f, 0f, false, true, 88f, 44f)
                horizontalLineToRelative(28f)
                verticalLineTo(84f)
                horizontalLineTo(88f)
                arcTo(20f, 20f, 0f, false, true, 68f, 64f)
                close()
                moveToRelative(20f, 84f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(40f)
                horizontalLineTo(88f)
                close()
                moveToRelative(28f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                horizontalLineToRelative(24f)
                close()
                moveToRelative(44f, -48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 160f, 148f)
                close()
            }
        }.build()
        return _FigmaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FigmaLogo: ImageVector? = null
