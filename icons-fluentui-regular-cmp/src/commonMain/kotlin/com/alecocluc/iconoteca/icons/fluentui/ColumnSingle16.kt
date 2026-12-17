package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColumnSingle16: ImageVector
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
                moveTo(5.75f, 2f)
                curveTo(4.78f, 2f, 4f, 2.78f, 4f, 3.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveTo(11f, 2.78f, 10.22f, 2f, 9.25f, 2f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(5f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineTo(3.75f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _ColumnSingle16!!
    }

@Suppress("ObjectPropertyName")
private var _ColumnSingle16: ImageVector? = null
