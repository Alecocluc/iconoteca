package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ColumnSingle16: ImageVector
    get() {
        if (_ColumnSingle16 != null) {
            return _ColumnSingle16!!
        }
        _ColumnSingle16 = ImageVector.Builder(
            name = "ColumnSingle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3.75f)
                curveTo(4f, 2.78f, 4.78f, 2f, 5.75f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.48f, 0f, 0.9f, 0.2f, 1.22f, 0.5f)
                horizontalLineToRelative(0.03f)
                verticalLineToRelative(0.03f)
                curveToRelative(0.3f, 0.31f, 0.5f, 0.74f, 0.5f, 1.22f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-3.5f)
                curveTo(4.78f, 14f, 4f, 13.22f, 4f, 12.25f)
                verticalLineToRelative(-8.5f)
                close()
                moveToRelative(1f, 8.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(6.25f)
                close()
            }
        }.build()
        return _ColumnSingle16!!
    }

@Suppress("ObjectPropertyName")
private var _ColumnSingle16: ImageVector? = null
