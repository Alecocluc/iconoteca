package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkSquare20: ImageVector
    get() {
        if (_LinkSquare20 != null) {
            return _LinkSquare20!!
        }
        _LinkSquare20 = ImageVector.Builder(
            name = "LinkSquare20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(6f)
                verticalLineTo(13f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 10.25f)
                verticalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 2f)
                horizontalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 13f, 4.75f)
                verticalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10.25f, 13f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(7f, 9.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9.75f, 7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 9.75f)
                verticalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 18f)
                horizontalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7f, 15.25f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _LinkSquare20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSquare20: ImageVector? = null
