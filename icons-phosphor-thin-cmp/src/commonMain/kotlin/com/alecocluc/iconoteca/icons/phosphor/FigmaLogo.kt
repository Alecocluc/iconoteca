package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FigmaLogo: ImageVector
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
                moveTo(176.46f, 96f)
                arcTo(36f, 36f, 0f, false, false, 160f, 28f)
                horizontalLineTo(88f)
                arcTo(36f, 36f, 0f, false, false, 71.54f, 96f)
                arcToRelative(36f, 36f, 0f, false, false, 1.56f, 64.76f)
                arcTo(40f, 40f, 0f, true, false, 132f, 196f)
                verticalLineTo(150.59f)
                arcTo(36f, 36f, 0f, true, false, 176.46f, 96f)
                close()
                moveTo(188f, 64f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(132f)
                verticalLineTo(36f)
                horizontalLineToRelative(28f)
                arcTo(28f, 28f, 0f, false, true, 188f, 64f)
                close()
                moveToRelative(-56f, 36f)
                horizontalLineToRelative(5.41f)
                arcToRelative(36.41f, 36.41f, 0f, false, false, -5.41f, 5.41f)
                close()
                moveTo(60f, 64f)
                arcTo(28f, 28f, 0f, false, true, 88f, 36f)
                horizontalLineToRelative(36f)
                verticalLineTo(92f)
                horizontalLineTo(88f)
                arcTo(28f, 28f, 0f, false, true, 60f, 64f)
                close()
                moveToRelative(64f, 132f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(0f, -40f)
                horizontalLineTo(88f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, -56f)
                horizontalLineToRelative(36f)
                close()
                moveToRelative(36f, 0f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 160f, 156f)
                close()
            }
        }.build()
        return _FigmaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FigmaLogo: ImageVector? = null
