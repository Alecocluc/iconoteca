package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneLaptop24: ImageVector
    get() {
        if (_PhoneLaptop24 != null) {
            return _PhoneLaptop24!!
        }
        _PhoneLaptop24 = ImageVector.Builder(
            name = "PhoneLaptop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 8f)
                curveTo(9.22f, 8f, 10f, 8.8f, 10f, 9.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4.5f)
                curveTo(2.78f, 21f, 2f, 20.22f, 2f, 19.25f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 8.8f, 2.78f, 8f, 3.75f, 8f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.1f, 0.25f, -0.25f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
                moveToRelative(-2f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.6f)
                close()
                moveToRelative(15f, -0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(10.25f)
                close()
                moveToRelative(-3f, -11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(7.25f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.25f)
                curveTo(4f, 5.78f, 4.78f, 5f, 5.75f, 5f)
                horizontalLineToRelative(12.5f)
                close()
            }
        }.build()
        return _PhoneLaptop24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneLaptop24: ImageVector? = null
