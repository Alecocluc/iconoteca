package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneDesktop28: ImageVector
    get() {
        if (_PhoneDesktop28 != null) {
            return _PhoneDesktop28!!
        }
        _PhoneDesktop28 = ImageVector.Builder(
            name = "PhoneDesktop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.25f)
                verticalLineTo(9f)
                horizontalLineToRelative(4.75f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(2.75f)
                horizontalLineTo(13f)
                verticalLineTo(22f)
                horizontalLineToRelative(7.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(-2.75f)
                horizontalLineToRelative(4.91f)
                arcTo(2.25f, 2.25f, 0f, false, false, 26f, 15.5f)
                verticalLineTo(4.25f)
                lineTo(26f, 4.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 23.75f, 2f)
                horizontalLineTo(7.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 5f, 4.26f)
                close()
                moveTo(12f, 17f)
                verticalLineToRelative(-4.75f)
                curveTo(12f, 11.01f, 11f, 10f, 9.75f, 10f)
                horizontalLineTo(4.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 2f, 12.26f)
                verticalLineTo(23.9f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4.26f, 26f)
                horizontalLineTo(9.9f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.1f, -2.25f)
                verticalLineTo(17f)
                close()
                moveToRelative(-4.25f, 4.5f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.6f)
                close()
            }
        }.build()
        return _PhoneDesktop28!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDesktop28: ImageVector? = null
