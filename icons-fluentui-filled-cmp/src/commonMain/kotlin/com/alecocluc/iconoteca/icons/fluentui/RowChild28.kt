package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RowChild28: ImageVector
    get() {
        if (_RowChild28 != null) {
            return _RowChild28!!
        }
        _RowChild28 = ImageVector.Builder(
            name = "RowChild28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 5.75f)
                verticalLineToRelative(4f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 18.25f)
                verticalLineToRelative(4f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22.25f, 25f)
                horizontalLineToRelative(-5.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14f, 22.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(-3.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7f, 17.25f)
                verticalLineTo(12.5f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 9.75f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _RowChild28!!
    }

@Suppress("ObjectPropertyName")
private var _RowChild28: ImageVector? = null
