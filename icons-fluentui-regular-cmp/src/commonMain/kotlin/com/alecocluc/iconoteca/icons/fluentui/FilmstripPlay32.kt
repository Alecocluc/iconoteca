package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FilmstripPlay32: ImageVector
    get() {
        if (_FilmstripPlay32 != null) {
            return _FilmstripPlay32!!
        }
        _FilmstripPlay32 = ImageVector.Builder(
            name = "FilmstripPlay32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(4f, 8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(25f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-1f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(1f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveTo(6f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9f)
                close()
                moveToRelative(1f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-1f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(7f, -7.95f)
                curveToRelative(0f, -0.81f, 0.88f, -1.31f, 1.58f, -0.9f)
                lineToRelative(5.6f, 3.27f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0f, 1.54f)
                lineToRelative(-5.6f, 3.28f)
                curveToRelative(-0.7f, 0.4f, -1.58f, -0.1f, -1.58f, -0.9f)
                verticalLineToRelative(-6.3f)
                close()
            }
        }.build()
        return _FilmstripPlay32!!
    }

@Suppress("ObjectPropertyName")
private var _FilmstripPlay32: ImageVector? = null
