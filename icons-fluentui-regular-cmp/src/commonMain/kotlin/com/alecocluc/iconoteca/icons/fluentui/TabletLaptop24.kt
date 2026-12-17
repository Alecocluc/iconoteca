package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabletLaptop24: ImageVector
    get() {
        if (_TabletLaptop24 != null) {
            return _TabletLaptop24!!
        }
        _TabletLaptop24 = ImageVector.Builder(
            name = "TabletLaptop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(4.75f)
                close()
                moveTo(4f, 10f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineTo(16.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveTo(20f, 5.78f, 19.22f, 5f, 18.25f, 5f)
                horizontalLineTo(5.75f)
                curveTo(4.78f, 5f, 4f, 5.78f, 4f, 6.75f)
                verticalLineTo(10f)
                close()
                moveToRelative(3.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(-3.5f, -6f)
                curveTo(3.01f, 11f, 2f, 12f, 2f, 13.25f)
                verticalLineToRelative(5.5f)
                curveTo(2f, 19.99f, 3f, 21f, 4.25f, 21f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(-0.75f, 2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _TabletLaptop24!!
    }

@Suppress("ObjectPropertyName")
private var _TabletLaptop24: ImageVector? = null
