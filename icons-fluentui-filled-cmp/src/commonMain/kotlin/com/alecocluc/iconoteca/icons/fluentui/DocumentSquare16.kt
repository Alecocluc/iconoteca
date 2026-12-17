package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSquare16: ImageVector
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
                moveTo(9f, 5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-8.5f)
                curveTo(2.78f, 14f, 2f, 13.22f, 2f, 12.25f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(1f, -3.42f)
                curveToRelative(0.27f, 0.08f, 0.52f, 0.23f, 0.72f, 0.43f)
                lineToRelative(2.77f, 2.77f)
                curveToRelative(0.2f, 0.2f, 0.35f, 0.45f, 0.43f, 0.72f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.08f)
                close()
            }
        }.build()
        return _DocumentSquare16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSquare16: ImageVector? = null
