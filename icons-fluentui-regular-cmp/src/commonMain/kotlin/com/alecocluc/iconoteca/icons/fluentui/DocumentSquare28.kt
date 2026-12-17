package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSquare28: ImageVector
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
                moveTo(15.42f, 3f)
                curveToRelative(0.73f, 0f, 1.43f, 0.29f, 1.95f, 0.8f)
                lineToRelative(6.82f, 6.83f)
                curveToRelative(0.52f, 0.52f, 0.81f, 1.22f, 0.81f, 1.95f)
                verticalLineToRelative(9.67f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22.25f, 25f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 22.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(9.67f)
                close()
                moveTo(5.75f, 4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(16.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15f, 10.25f)
                verticalLineTo(4.5f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(10.75f, 5.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.19f)
                lineTo(16.5f, 5.06f)
                verticalLineToRelative(5.19f)
                close()
            }
        }.build()
        return _DocumentSquare28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare28: ImageVector? = null
