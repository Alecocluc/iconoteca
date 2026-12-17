package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FilmstripImage24: ImageVector
    get() {
        if (_FilmstripImage24 != null) {
            return _FilmstripImage24!!
        }
        _FilmstripImage24 = ImageVector.Builder(
            name = "FilmstripImage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(9.5f)
                curveTo(16.55f, 2f, 18f, 3.46f, 18f, 5.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5.75f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 12.25f)
                verticalLineTo(16f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 12.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveTo(4.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 4.75f, 4f)
                close()
                moveToRelative(0.75f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(15.25f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(5.5f, 12.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, -0.5f)
                curveTo(9f, 10.45f, 10.46f, 9f, 12.25f, 9f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.6f, -0.17f, 1.18f, -0.46f, 1.67f)
                lineToRelative(-4.49f, -4.31f)
                curveToRelative(-0.86f, -0.81f, -2.2f, -0.81f, -3.07f, 0f)
                lineToRelative(-4.5f, 4.34f)
                curveToRelative(-0.3f, -0.5f, -0.48f, -1.08f, -0.48f, -1.7f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(8.75f, 2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(-5.5f, 7.5f)
                curveToRelative(-0.63f, 0f, -1.21f, -0.18f, -1.71f, -0.49f)
                lineToRelative(4.46f, -4.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0f)
                lineToRelative(4.47f, 4.28f)
                curveToRelative(-0.5f, 0.32f, -1.1f, 0.51f, -1.75f, 0.51f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _FilmstripImage24!!
    }

@Suppress("ObjectPropertyName")
private var _FilmstripImage24: ImageVector? = null
