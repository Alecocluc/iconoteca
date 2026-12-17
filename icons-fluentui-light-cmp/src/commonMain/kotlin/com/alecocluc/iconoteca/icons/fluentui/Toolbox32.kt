package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Toolbox32: ImageVector
    get() {
        if (_Toolbox32 != null) {
            return _Toolbox32!!
        }
        _Toolbox32 = ImageVector.Builder(
            name = "Toolbox32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 9f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 10.75f)
                verticalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 28f)
                horizontalLineToRelative(22.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 30f, 25.25f)
                verticalLineToRelative(-14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 27.25f, 8f)
                horizontalLineTo(23f)
                verticalLineTo(6.25f)
                curveTo(23f, 4.45f, 21.54f, 3f, 19.75f, 3f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-7.5f, 6f)
                horizontalLineToRelative(22.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(16f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(16f)
                horizontalLineTo(3f)
                verticalLineToRelative(-5.25f)
                curveTo(3f, 9.78f, 3.78f, 9f, 4.75f, 9f)
                close()
                moveTo(3f, 17f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 27f, 3f, 26.22f, 3f, 25.25f)
                verticalLineTo(17f)
                close()
                moveToRelative(7f, -9f)
                verticalLineTo(6.25f)
                curveTo(10f, 5.01f, 11f, 4f, 12.25f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _Toolbox32!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox32: ImageVector? = null
