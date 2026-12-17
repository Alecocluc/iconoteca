package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WalletCreditCard32: ImageVector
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
                moveTo(18.96f, 4.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.08f)
                lineToRelative(1.09f, 0.86f)
                lineTo(16.8f, 10f)
                horizontalLineToRelative(2.54f)
                lineToRelative(2.97f, -3.78f)
                lineToRelative(2.5f, 2.01f)
                curveToRelative(0.23f, 0.18f, 0.26f, 0.5f, 0.07f, 0.72f)
                lineToRelative(-0.9f, 1.05f)
                horizontalLineToRelative(2.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.52f, -3.33f)
                lineToRelative(-5.14f, -4.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.52f, 0.4f)
                lineTo(11.8f, 10f)
                horizontalLineToRelative(2.56f)
                lineToRelative(4.6f, -5.81f)
                close()
                moveTo(21f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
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
                moveTo(5f, 24.5f)
                verticalLineTo(12.83f)
                arcTo(3f, 3f, 0f, false, false, 6f, 13f)
                horizontalLineToRelative(18.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                close()
            }
        }.build()
        return _WalletCreditCard32!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard32: ImageVector? = null
