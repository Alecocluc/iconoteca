package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vip32: ImageVector
    get() {
        if (_Vip32 != null) {
            return _Vip32!!
        }
        _Vip32 = ImageVector.Builder(
            name = "Vip32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                close()
                moveToRelative(-19f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineToRelative(-19f)
                close()
                moveToRelative(5.07f, 6.13f)
                arcToRelative(1f, 1f, 0f, false, true, 1.86f, 0.74f)
                lineToRelative(-2.66f, 6.76f)
                arcToRelative(1.37f, 1.37f, 0f, false, true, -2.54f, 0f)
                lineToRelative(-2.66f, -6.76f)
                arcToRelative(1f, 1f, 0f, false, true, 1.86f, -0.74f)
                lineTo(9.5f, 17.4f)
                lineToRelative(2.07f, -5.27f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6.75f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.75f)
                close()
                moveTo(21f, 16f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(21f)
                verticalLineTo(16f)
                close()
            }
        }.build()
        return _Vip32!!
    }

@Suppress("ObjectPropertyName")
private var _Vip32: ImageVector? = null
