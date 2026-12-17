package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Note16: ImageVector
    get() {
        if (_Note16 != null) {
            return _Note16!!
        }
        _Note16 = ImageVector.Builder(
            name = "Note16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(3.67f)
                curveToRelative(0.66f, 0f, 1.3f, -0.26f, 1.77f, -0.73f)
                lineToRelative(3.33f, -3.33f)
                curveToRelative(0.47f, -0.47f, 0.73f, -1.1f, 0.73f, -1.77f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 10.5f)
                verticalLineTo(13f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(6f, 8.25f)
                verticalLineTo(10.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.19f, 0.23f)
                lineToRelative(-3.33f, 3.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.23f, 0.2f)
                close()
            }
        }.build()
        return _Note16!!
    }

@Suppress("ObjectPropertyName")
private var _Note16: ImageVector? = null
