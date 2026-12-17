package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutDynamic24: ImageVector
    get() {
        if (_LayoutDynamic24 != null) {
            return _LayoutDynamic24!!
        }
        _LayoutDynamic24 = ImageVector.Builder(
            name = "LayoutDynamic24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(21f)
                close()
                moveTo(21f, 17.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(10f)
                verticalLineToRelative(-5.5f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2.25f)
                close()
                moveTo(8.5f, 14f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(9.25f, -11f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(14f)
                horizontalLineTo(10f)
                verticalLineTo(3f)
                horizontalLineToRelative(7.75f)
                close()
            }
        }.build()
        return _LayoutDynamic24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutDynamic24: ImageVector? = null
