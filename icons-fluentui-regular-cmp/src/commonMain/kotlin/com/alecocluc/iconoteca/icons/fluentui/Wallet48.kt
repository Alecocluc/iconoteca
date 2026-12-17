package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wallet48: ImageVector
    get() {
        if (_Wallet48 != null) {
            return _Wallet48!!
        }
        _Wallet48 = ImageVector.Builder(
            name = "Wallet48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.25f, 26f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(6f, 10f)
                verticalLineToRelative(25.75f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(24.5f)
                curveTo(40.2f, 42f, 43f, 39.2f, 43f, 35.75f)
                verticalLineToRelative(-17.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -5f, -6.13f)
                verticalLineToRelative(-1.87f)
                curveTo(38f, 7.9f, 36.1f, 6f, 33.75f, 6f)
                horizontalLineToRelative(-23.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.24f, 4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(29.5f, 0.25f)
                verticalLineTo(12f)
                horizontalLineTo(10.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                horizontalLineToRelative(23.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                close()
                moveToRelative(-27f, 4.25f)
                horizontalLineToRelative(28.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(17.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-24.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(14.5f)
                close()
            }
        }.build()
        return _Wallet48!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet48: ImageVector? = null
