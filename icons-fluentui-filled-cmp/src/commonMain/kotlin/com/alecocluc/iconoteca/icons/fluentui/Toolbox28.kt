package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Toolbox28: ImageVector
    get() {
        if (_Toolbox28 != null) {
            return _Toolbox28!!
        }
        _Toolbox28 = ImageVector.Builder(
            name = "Toolbox28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 8f, 2f, 9f, 2f, 10.25f)
                verticalLineTo(14f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(26f)
                verticalLineToRelative(-3.75f)
                curveTo(26f, 9f, 25f, 8f, 23.75f, 8f)
                horizontalLineTo(20f)
                verticalLineTo(6.25f)
                curveTo(20f, 5f, 19f, 4f, 17.75f, 4f)
                horizontalLineToRelative(-7.5f)
                curveTo(9.01f, 4f, 8f, 5f, 8f, 6.25f)
                close()
                moveToRelative(2.25f, -0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.42f, 0f, 0.75f, 0.33f, 0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(-9f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(26f, 15.5f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(15.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(15.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(6.25f)
                curveTo(2f, 22.99f, 3f, 24f, 4.25f, 24f)
                horizontalLineToRelative(19.5f)
                curveTo(25f, 24f, 26f, 22.99f, 26f, 21.75f)
                verticalLineTo(15.5f)
                close()
            }
        }.build()
        return _Toolbox28!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox28: ImageVector? = null
