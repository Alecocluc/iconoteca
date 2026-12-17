package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneTablet24: ImageVector
    get() {
        if (_PhoneTablet24 != null) {
            return _PhoneTablet24!!
        }
        _PhoneTablet24 = ImageVector.Builder(
            name = "PhoneTablet24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 7f)
                curveTo(9.22f, 7f, 10f, 7.78f, 10f, 8.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4.5f)
                curveTo(2.78f, 20f, 2f, 19.22f, 2f, 18.25f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 7.78f, 2.78f, 7f, 3.75f, 7f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(-2f, 9.5f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.49f)
                horizontalLineToRelative(0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.49f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(19.75f, 4f)
                curveToRelative(1.19f, 0f, 2.16f, 0.93f, 2.24f, 2.1f)
                verticalLineToRelative(8.65f)
                curveToRelative(0f, 1.2f, -0.92f, 2.17f, -2.09f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(11f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.66f, 6f)
                horizontalLineTo(6.01f)
                arcTo(2.25f, 2.25f, 0f, false, true, 8.1f, 4f)
                horizontalLineToRelative(11.66f)
                close()
                moveToRelative(-4.5f, 9.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _PhoneTablet24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneTablet24: ImageVector? = null
