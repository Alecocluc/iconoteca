package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WalletCreditCard32: ImageVector
    get() {
        if (_WalletCreditCard32 != null) {
            return _WalletCreditCard32!!
        }
        _WalletCreditCard32 = ImageVector.Builder(
            name = "WalletCreditCard32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.67f, 4.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.09f)
                lineTo(14.35f, 10f)
                horizontalLineToRelative(-2.55f)
                lineToRelative(5.59f, -7.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.52f, -0.4f)
                lineToRelative(5.14f, 4.12f)
                arcTo(2.5f, 2.5f, 0f, false, true, 26.6f, 10f)
                horizontalLineToRelative(-2.62f)
                lineToRelative(0.91f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.07f, -0.72f)
                lineToRelative(-2.5f, -2f)
                lineTo(19.34f, 10f)
                horizontalLineTo(16.8f)
                lineToRelative(3.95f, -5.03f)
                lineToRelative(-1.08f, -0.86f)
                close()
                moveTo(6f, 7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(14.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.58f)
                lineToRelative(1.6f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(15f, 12f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
            }
        }.build()
        return _WalletCreditCard32!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard32: ImageVector? = null
