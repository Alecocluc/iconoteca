package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Toolbox24: ImageVector
    get() {
        if (_Toolbox24 != null) {
            return _Toolbox24!!
        }
        _Toolbox24 = ImageVector.Builder(
            name = "Toolbox24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 7f, 2f, 8f, 2f, 9.25f)
                verticalLineToRelative(8.5f)
                curveTo(2f, 18.99f, 3f, 20f, 4.25f, 20f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1.01f, 2.25f, -2.25f)
                verticalLineToRelative(-8.5f)
                curveTo(22f, 8.01f, 21f, 7f, 19.75f, 7f)
                horizontalLineTo(17f)
                verticalLineToRelative(-0.75f)
                curveTo(17f, 5.01f, 16f, 4f, 14.75f, 4f)
                horizontalLineToRelative(-5.5f)
                curveTo(8.01f, 4f, 7f, 5.01f, 7f, 6.25f)
                close()
                moveToRelative(2.25f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(7f, 8.5f)
                horizontalLineToRelative(12.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(7f)
                close()
                moveToRelative(9f, 4.5f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _Toolbox24!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox24: ImageVector? = null
