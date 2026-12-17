package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Note16: ImageVector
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
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 10.5f)
                verticalLineTo(14f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(7f, 9.36f)
                curveToRelative(0.35f, -0.12f, 0.67f, -0.32f, 0.94f, -0.6f)
                lineToRelative(3.33f, -3.32f)
                curveToRelative(0.27f, -0.27f, 0.47f, -0.59f, 0.59f, -0.94f)
                horizontalLineTo(10.5f)
                curveTo(9.67f, 9f, 9f, 9.67f, 9f, 10.5f)
                verticalLineToRelative(3.36f)
                close()
            }
        }.build()
        return _Note16!!
    }

@Suppress("ObjectPropertyName")
private var _Note16: ImageVector? = null
