package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wallet32: ImageVector
    get() {
        if (_Wallet32 != null) {
            return _Wallet32!!
        }
        _Wallet32 = ImageVector.Builder(
            name = "Wallet32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(16.75f)
                curveTo(24.55f, 3f, 26f, 4.46f, 26f, 6.25f)
                verticalLineToRelative(1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3f, 4.25f)
                verticalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(6.25f)
                horizontalLineToRelative(0.01f)
                lineTo(3f, 6f)
                close()
                moveToRelative(21.5f, 3f)
                horizontalLineTo(5f)
                verticalLineToRelative(15.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 9f)
                close()
                moveTo(24f, 6.25f)
                curveTo(24f, 5.56f, 23.44f, 5f, 22.75f, 5f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-0.75f)
                close()
            }
        }.build()
        return _Wallet32!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet32: ImageVector? = null
