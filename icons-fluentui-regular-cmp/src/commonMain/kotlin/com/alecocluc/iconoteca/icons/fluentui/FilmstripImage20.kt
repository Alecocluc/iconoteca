package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FilmstripImage20: ImageVector
    get() {
        if (_FilmstripImage20 != null) {
            return _FilmstripImage20!!
        }
        _FilmstripImage20 = ImageVector.Builder(
            name = "FilmstripImage20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(16f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-8f, -0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 8f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 15.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(10.5f, 9f)
                curveTo(9.67f, 9f, 9f, 9.67f, 9f, 10.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.65f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(1.71f, 1.71f, 0f, false, true, 2.42f, 0f)
                lineToRelative(2.64f, 2.65f)
                curveToRelative(0.1f, -0.2f, 0.15f, -0.42f, 0.15f, -0.65f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(2f, 5.2f)
                lineToRelative(-2.65f, 2.65f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                horizontalLineToRelative(5f)
                curveToRelative(0.23f, 0f, 0.45f, -0.05f, 0.65f, -0.15f)
                lineToRelative(-2.65f, -2.64f)
                arcToRelative(0.71f, 0.71f, 0f, false, false, -1f, 0f)
                close()
                moveTo(4.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(7.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(4.5f, 6.75f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _FilmstripImage20!!
    }

@Suppress("ObjectPropertyName")
private var _FilmstripImage20: ImageVector? = null
