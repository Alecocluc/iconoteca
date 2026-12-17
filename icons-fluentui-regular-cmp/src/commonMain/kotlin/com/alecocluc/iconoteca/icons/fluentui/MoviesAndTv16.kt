package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoviesAndTv16: ImageVector
    get() {
        if (_MoviesAndTv16 != null) {
            return _MoviesAndTv16!!
        }
        _MoviesAndTv16 = ImageVector.Builder(
            name = "MoviesAndTv16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.22f, 4.25f)
                lineTo(7.09f, 6.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, 0.08f)
                lineTo(4.75f, 7f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 12.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.1f, 0.03f, -0.2f, 0.09f, -0.29f)
                lineToRelative(-0.2f, -0.6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3.46f)
                lineToRelative(6.66f, -2.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.15f, 1.6f)
                lineToRelative(0.23f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.63f)
                close()
                moveToRelative(-3.75f, 0.16f)
                lineToRelative(1.29f, -2.23f)
                lineToRelative(-0.3f, 0.07f)
                lineToRelative(-1.24f, 0.4f)
                lineToRelative(-1.3f, 2.27f)
                lineToRelative(1.55f, -0.5f)
                close()
                moveToRelative(2.3f, -1.98f)
                lineToRelative(-0.02f, 0.04f)
                lineToRelative(-0.85f, 1.48f)
                lineToRelative(1.53f, -0.5f)
                lineToRelative(-0.07f, -0.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.6f, -0.78f)
                close()
                moveToRelative(-3.97f, 0.69f)
                lineToRelative(-1.56f, 0.5f)
                lineToRelative(-1.3f, 2.27f)
                lineToRelative(1.55f, -0.51f)
                lineToRelative(1.3f, -2.26f)
                close()
                moveTo(2.92f, 6.54f)
                lineToRelative(0.59f, -0.2f)
                lineToRelative(1.3f, -2.26f)
                lineToRelative(-1f, 0.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.96f, 1.9f)
                lineToRelative(0.07f, 0.23f)
                close()
                moveTo(3f, 8f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _MoviesAndTv16!!
    }

@Suppress("ObjectPropertyName")
private var _MoviesAndTv16: ImageVector? = null
