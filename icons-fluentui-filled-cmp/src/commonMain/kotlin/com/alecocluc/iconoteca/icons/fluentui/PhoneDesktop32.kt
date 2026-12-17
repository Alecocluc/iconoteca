package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneDesktop32: ImageVector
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
                moveTo(5f, 5.25f)
                curveTo(5f, 3.45f, 6.46f, 2f, 8.25f, 2f)
                horizontalLineToRelative(18.5f)
                curveTo(28.55f, 2f, 30f, 3.46f, 30f, 5.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(22f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-9.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(20f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(-5.75f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.75f, -4.75f)
                horizontalLineTo(5f)
                verticalLineTo(5.26f)
                close()
                moveToRelative(-3f, 10f)
                curveTo(2f, 13.45f, 3.46f, 12f, 5.25f, 12f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-4.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 26.75f)
                verticalLineToRelative(-11.5f)
                close()
                moveTo(6f, 26f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _PhoneDesktop32!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDesktop32: ImageVector? = null
