package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSquare28: ImageVector
    get() {
        if (_DocumentSquare28 != null) {
            return _DocumentSquare28!!
        }
        _DocumentSquare28 = ImageVector.Builder(
            name = "DocumentSquare28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 10.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.75f, 13f)
                horizontalLineTo(25f)
                verticalLineToRelative(9.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22.25f, 25f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 22.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineTo(15f)
                verticalLineToRelative(7.25f)
                close()
                moveToRelative(1.5f, -7.03f)
                curveToRelative(0.32f, 0.14f, 0.62f, 0.33f, 0.87f, 0.59f)
                lineToRelative(6.82f, 6.82f)
                curveToRelative(0.26f, 0.25f, 0.45f, 0.55f, 0.59f, 0.87f)
                horizontalLineToRelative(-7.03f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(3.22f)
                close()
            }
        }.build()
        return _DocumentSquare28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare28: ImageVector? = null
