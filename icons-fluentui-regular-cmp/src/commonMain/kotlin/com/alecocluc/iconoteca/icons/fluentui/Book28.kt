package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Book28: ImageVector
    get() {
        if (_Book28 != null) {
            return _Book28!!
        }
        _Book28 = ImageVector.Builder(
            name = "Book28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8.75f, 26f)
                horizontalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.24f, -2f)
                horizontalLineTo(21.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineTo(8.75f)
                close()
                moveTo(21.5f, 21f)
                horizontalLineToRelative(-15f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(21f)
                close()
                moveTo(9.75f, 5.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(10f, 9f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _Book28!!
    }

@Suppress("ObjectPropertyName")
private var _Book28: ImageVector? = null
