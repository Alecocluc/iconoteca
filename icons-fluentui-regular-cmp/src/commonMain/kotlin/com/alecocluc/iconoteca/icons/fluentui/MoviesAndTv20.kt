package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoviesAndTv20: ImageVector
    get() {
        if (_MoviesAndTv20 != null) {
            return _MoviesAndTv20!!
        }
        _MoviesAndTv20 = ImageVector.Builder(
            name = "MoviesAndTv20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.13f, 5.38f)
                lineTo(7.03f, 8f)
                horizontalLineToRelative(9.47f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.57f)
                lineToRelative(-0.26f, -0.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.71f, -3.09f)
                lineTo(13.1f, 2.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.1f, 1.7f)
                lineToRelative(0.27f, 0.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.34f, 0.62f)
                close()
                moveTo(3.84f, 7.88f)
                lineToRelative(0.6f, -0.17f)
                lineTo(5.9f, 5.2f)
                lineToRelative(-1.16f, 0.33f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.7f, 7.4f)
                lineToRelative(0.14f, 0.48f)
                close()
                moveToRelative(2f, -0.57f)
                lineToRelative(2.11f, -0.61f)
                lineTo(9.4f, 4.2f)
                lineToRelative(-2.13f, 0.61f)
                lineToRelative(-0.02f, 0.04f)
                lineToRelative(-1.42f, 2.46f)
                close()
                moveToRelative(5.62f, -1.63f)
                lineToRelative(1.44f, -2.5f)
                lineToRelative(-2.12f, 0.62f)
                lineToRelative(-0.03f, 0.05f)
                lineTo(9.34f, 6.3f)
                lineToRelative(2.12f, -0.62f)
                close()
                moveToRelative(2.68f, -2.65f)
                curveToRelative(0f, 0.02f, 0f, 0.03f, -0.02f, 0.04f)
                lineToRelative(-1.27f, 2.22f)
                lineToRelative(2.52f, -0.73f)
                lineToRelative(-0.14f, -0.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.09f, -1.05f)
                close()
                moveTo(4f, 9f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _MoviesAndTv20!!
    }

@Suppress("ObjectPropertyName")
private var _MoviesAndTv20: ImageVector? = null
