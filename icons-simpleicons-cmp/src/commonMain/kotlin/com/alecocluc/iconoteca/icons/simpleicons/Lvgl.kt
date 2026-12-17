package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lvgl: ImageVector
    get() {
        if (_Lvgl != null) {
            return _Lvgl!!
        }
        _Lvgl = ImageVector.Builder(
            name = "Lvgl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.23f, 16.615f)
                horizontalLineToRelative(5.54f)
                curveToRelative(0.51f, 0f, 0.922f, 0.412f, 0.922f, 0.923f)
                verticalLineToRelative(5.539f)
                arcToRelative(0.921f, 0.921f, 0f, false, true, -0.923f, 0.923f)
                horizontalLineTo(9.231f)
                arcToRelative(0.921f, 0.921f, 0f, false, true, -0.923f, -0.923f)
                verticalLineToRelative(-5.539f)
                curveToRelative(0f, -0.511f, 0.411f, -0.923f, 0.923f, -0.923f)
                close()
                moveTo(0f, 17.538f)
                curveToRelative(0f, -0.51f, 0.413f, -0.923f, 0.923f, -0.923f)
                horizontalLineToRelative(5.539f)
                curveToRelative(0.51f, 0f, 0.923f, 0.413f, 0.923f, 0.923f)
                verticalLineToRelative(5.539f)
                curveToRelative(0f, 0.51f, -0.414f, 0.923f, -0.923f, 0.923f)
                horizontalLineTo(2.769f)
                arcTo(2.77f, 2.77f, 0f, false, true, 0f, 21.23f)
                close()
                moveToRelative(0.923f, -9.23f)
                horizontalLineToRelative(5.539f)
                curveToRelative(0.511f, 0f, 0.923f, 0.411f, 0.923f, 0.922f)
                verticalLineToRelative(5.539f)
                arcToRelative(0.921f, 0.921f, 0f, false, true, -0.923f, 0.923f)
                horizontalLineTo(0.923f)
                arcTo(0.921f, 0.921f, 0f, false, true, 0f, 14.769f)
                verticalLineTo(9.23f)
                curveToRelative(0f, -0.511f, 0.412f, -0.923f, 0.923f, -0.923f)
                close()
                moveTo(2.77f, 0f)
                arcTo(2.77f, 2.77f, 0f, false, false, 0f, 2.769f)
                verticalLineTo(6.46f)
                curveToRelative(0f, 0.51f, 0.413f, 0.923f, 0.923f, 0.923f)
                horizontalLineToRelative(5.539f)
                curveToRelative(1.02f, 0f, 1.846f, 0.827f, 1.846f, 1.846f)
                verticalLineToRelative(5.539f)
                curveToRelative(0f, 0.51f, 0.413f, 0.923f, 0.923f, 0.923f)
                horizontalLineToRelative(5.538f)
                curveToRelative(1.02f, 0f, 1.847f, 0.826f, 1.847f, 1.846f)
                verticalLineToRelative(5.539f)
                curveToRelative(0f, 0.51f, 0.413f, 0.923f, 0.923f, 0.923f)
                horizontalLineToRelative(3.692f)
                arcTo(2.77f, 2.77f, 0f, false, false, 24f, 21.23f)
                verticalLineTo(2.77f)
                arcToRelative(2.77f, 2.77f, 0f, false, false, -2.77f, -2.77f)
                close()
                moveToRelative(18f, 1.846f)
                arcToRelative(1.385f, 1.385f, 0f, true, true, 0f, 2.769f)
                arcToRelative(1.385f, 1.385f, 0f, false, true, 0f, -2.77f)
                close()
            }
        }.build()
        return _Lvgl!!
    }

@Suppress("ObjectPropertyName")
private var _Lvgl: ImageVector? = null
