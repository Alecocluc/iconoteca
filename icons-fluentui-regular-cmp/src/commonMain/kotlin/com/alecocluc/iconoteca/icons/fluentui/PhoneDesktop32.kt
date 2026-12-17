package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneDesktop32: ImageVector
    get() {
        if (_PhoneDesktop32 != null) {
            return _PhoneDesktop32!!
        }
        _PhoneDesktop32 = ImageVector.Builder(
            name = "PhoneDesktop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 5.25f)
                verticalLineToRelative(5.26f)
                lineToRelative(0.25f, -0.01f)
                horizontalLineTo(7f)
                verticalLineTo(5.25f)
                curveTo(7f, 4.56f, 7.56f, 4f, 8.25f, 4f)
                horizontalLineToRelative(18.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(20f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(30f, 3.45f, 28.54f, 2f, 26.75f, 2f)
                horizontalLineTo(8.25f)
                close()
                moveTo(2f, 15.25f)
                curveTo(2f, 13.45f, 3.46f, 12f, 5.25f, 12f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-4.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 26.75f)
                verticalLineToRelative(-11.5f)
                close()
                moveTo(5.25f, 14f)
                curveTo(4.56f, 14f, 4f, 14.56f, 4f, 15.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-11.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(7f, 25f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _PhoneDesktop32!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDesktop32: ImageVector? = null
