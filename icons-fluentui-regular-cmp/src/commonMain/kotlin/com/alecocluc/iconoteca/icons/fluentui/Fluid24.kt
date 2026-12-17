package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Fluid24: ImageVector
    get() {
        if (_Fluid24 != null) {
            return _Fluid24!!
        }
        _Fluid24 = ImageVector.Builder(
            name = "Fluid24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 5f)
                horizontalLineToRelative(5.75f)
                curveTo(17.98f, 5f, 19f, 6f, 19f, 7.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(11f)
                verticalLineTo(5f)
                close()
                moveToRelative(-4.5f, 6f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 0.4f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(11f)
                verticalLineTo(19f)
                horizontalLineTo(7.25f)
                curveTo(6.01f, 19f, 5f, 17.98f, 5f, 16.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(2f, 4.25f)
                curveTo(2f, 3.01f, 3f, 2f, 4.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveTo(8.99f, 2f, 10f, 3f, 10f, 4.25f)
                verticalLineToRelative(3.5f)
                curveTo(10f, 8.99f, 9f, 10f, 7.75f, 10f)
                horizontalLineToRelative(-3.5f)
                curveTo(3.01f, 10f, 2f, 9f, 2f, 7.75f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(12f, 14.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5.5f)
                curveTo(13.01f, 22f, 12f, 21f, 12f, 19.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _Fluid24!!
    }

@Suppress("ObjectPropertyName")
private var _Fluid24: ImageVector? = null
