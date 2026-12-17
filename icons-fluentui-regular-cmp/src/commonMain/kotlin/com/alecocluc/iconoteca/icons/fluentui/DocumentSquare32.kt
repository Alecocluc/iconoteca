package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSquare32: ImageVector
    get() {
        if (_DocumentSquare32 != null) {
            return _DocumentSquare32!!
        }
        _DocumentSquare32 = ImageVector.Builder(
            name = "DocumentSquare32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.07f, 3f)
                curveToRelative(0.86f, 0f, 1.69f, 0.34f, 2.3f, 0.95f)
                lineToRelative(6.68f, 6.68f)
                curveToRelative(0.6f, 0.61f, 0.95f, 1.44f, 0.95f, 2.3f)
                verticalLineToRelative(12.82f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 25.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(12.82f)
                close()
                moveTo(6.25f, 5f)
                curveTo(5.56f, 5f, 5f, 5.56f, 5f, 6.25f)
                verticalLineToRelative(19.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(14f)
                horizontalLineToRelative(-5.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 18f, 10.75f)
                verticalLineTo(5f)
                horizontalLineTo(6.25f)
                close()
                moveTo(20f, 10.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.34f)
                lineTo(20f, 5.41f)
                verticalLineToRelative(5.34f)
                close()
            }
        }.build()
        return _DocumentSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare32: ImageVector? = null
