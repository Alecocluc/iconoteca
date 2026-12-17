package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MoviesAndTv24: ImageVector
    get() {
        if (_MoviesAndTv24 != null) {
            return _MoviesAndTv24!!
        }
        _MoviesAndTv24 = ImageVector.Builder(
            name = "MoviesAndTv24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.73f, 3.88f)
                lineToRelative(0.05f, 0.15f)
                lineToRelative(0.55f, 1.93f)
                curveToRelative(0.1f, 0.36f, -0.08f, 0.74f, -0.42f, 0.89f)
                lineToRelative(-0.1f, 0.03f)
                lineTo(9.1f, 9.96f)
                horizontalLineToRelative(11.16f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(8.6f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.57f, 2.74f)
                horizontalLineTo(5.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.74f, -2.57f)
                lineTo(3f, 19.2f)
                verticalLineToRelative(-8.4f)
                lineTo(2.48f, 9f)
                curveToRelative(-0.4f, -1.41f, 0.36f, -2.87f, 1.72f, -3.35f)
                lineToRelative(0.16f, -0.06f)
                lineToRelative(12.02f, -3.44f)
                curveToRelative(1.4f, -0.4f, 2.87f, 0.36f, 3.35f, 1.73f)
                close()
                moveTo(6.27f, 6.6f)
                lineToRelative(-1.5f, 0.43f)
                curveToRelative(-0.61f, 0.17f, -1f, 0.8f, -0.88f, 1.42f)
                lineToRelative(0.03f, 0.12f)
                lineToRelative(0.34f, 1.2f)
                lineToRelative(0.3f, -0.08f)
                lineToRelative(1.71f, -3.1f)
                close()
                moveToRelative(4.76f, -1.37f)
                lineToRelative(-2.72f, 0.78f)
                lineToRelative(-1.71f, 3.1f)
                lineToRelative(2.72f, -0.79f)
                lineToRelative(1.7f, -3.09f)
                close()
                moveToRelative(4.76f, -1.36f)
                lineToRelative(-2.72f, 0.78f)
                lineToRelative(-1.71f, 3.09f)
                lineToRelative(2.71f, -0.78f)
                lineToRelative(1.72f, -3.1f)
                close()
                moveToRelative(1.84f, -0.23f)
                lineToRelative(-1.52f, 2.74f)
                lineToRelative(2.57f, -0.74f)
                lineToRelative(-0.34f, -1.2f)
                curveToRelative(-0.1f, -0.38f, -0.38f, -0.66f, -0.7f, -0.8f)
                close()
            }
        }.build()
        return _MoviesAndTv24!!
    }

@Suppress("ObjectPropertyName")
private var _MoviesAndTv24: ImageVector? = null
