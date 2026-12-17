package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneTablet20: ImageVector
    get() {
        if (_PhoneTablet20 != null) {
            return _PhoneTablet20!!
        }
        _PhoneTablet20 = ImageVector.Builder(
            name = "PhoneTablet20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.84f, 4f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, -0.84f, 0.8f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineTo(4.8f)
                curveTo(4f, 3.8f, 4.84f, 3f, 5.84f, 3f)
                horizontalLineToRelative(10.32f)
                curveToRelative(1f, 0f, 1.84f, 0.8f, 1.84f, 1.8f)
                verticalLineToRelative(7.4f)
                curveToRelative(0f, 1f, -0.84f, 1.8f, -1.84f, 1.8f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(6.16f)
                curveToRelative(0.48f, 0f, 0.84f, -0.37f, 0.84f, -0.8f)
                verticalLineTo(4.8f)
                curveToRelative(0f, -0.43f, -0.36f, -0.8f, -0.84f, -0.8f)
                horizontalLineTo(5.84f)
                close()
                moveTo(10f, 12f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
                moveTo(2f, 8.5f)
                curveTo(2f, 7.67f, 2.67f, 7f, 3.5f, 7f)
                horizontalLineToRelative(4f)
                curveTo(8.33f, 7f, 9f, 7.67f, 9f, 8.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 16.5f)
                verticalLineToRelative(-8f)
                close()
                moveTo(3.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _PhoneTablet20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneTablet20: ImageVector? = null
