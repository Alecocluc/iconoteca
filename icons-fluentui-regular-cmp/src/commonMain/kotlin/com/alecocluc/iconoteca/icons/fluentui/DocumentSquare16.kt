package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSquare16: ImageVector
    get() {
        if (_DocumentSquare16 != null) {
            return _DocumentSquare16!!
        }
        _DocumentSquare16 = ImageVector.Builder(
            name = "DocumentSquare16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.48f, 2f)
                curveToRelative(0.47f, 0f, 0.91f, 0.18f, 1.24f, 0.51f)
                lineToRelative(2.77f, 2.77f)
                curveToRelative(0.33f, 0.33f, 0.51f, 0.77f, 0.51f, 1.24f)
                verticalLineToRelative(5.73f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-8.5f)
                curveTo(2.78f, 14f, 2f, 13.22f, 2f, 12.25f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(5.73f)
                close()
                moveTo(3.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 5.5f)
                verticalLineTo(3f)
                horizontalLineTo(3.75f)
                close()
                moveTo(10f, 5.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.3f)
                lineToRelative(-0.02f, -0.01f)
                lineToRelative(-2.77f, -2.77f)
                lineToRelative(-0.01f, -0.01f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _DocumentSquare16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare16: ImageVector? = null
