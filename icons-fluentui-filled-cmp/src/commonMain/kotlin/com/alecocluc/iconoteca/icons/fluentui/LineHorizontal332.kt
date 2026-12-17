package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineHorizontal332: ImageVector
    get() {
        if (_LineHorizontal332 != null) {
            return _LineHorizontal332!!
        }
        _LineHorizontal332 = ImageVector.Builder(
            name = "LineHorizontal332",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                curveTo(2f, 5.56f, 2.56f, 5f, 3.25f, 5f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 7.5f, 2f, 6.94f, 2f, 6.25f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(3.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(3.25f, 25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(3.25f)
                close()
            }
        }.build()
        return _LineHorizontal332!!
    }

@Suppress("ObjectPropertyName")
private var _LineHorizontal332: ImageVector? = null
