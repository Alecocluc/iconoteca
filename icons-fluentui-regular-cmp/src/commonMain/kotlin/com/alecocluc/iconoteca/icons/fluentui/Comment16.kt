package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Comment16: ImageVector
    get() {
        if (_Comment16 != null) {
            return _Comment16!!
        }
        _Comment16 = ImageVector.Builder(
            name = "Comment16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 4.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8.69f)
                lineToRelative(-3.06f, 2.68f)
                arcTo(0.98f, 0.98f, 0f, false, true, 4f, 13.94f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(3.5f, 3f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.9f)
                lineTo(8.31f, 11f)
                horizontalLineToRelative(4.19f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Comment16!!
    }

@Suppress("ObjectPropertyName")
private var _Comment16: ImageVector? = null
