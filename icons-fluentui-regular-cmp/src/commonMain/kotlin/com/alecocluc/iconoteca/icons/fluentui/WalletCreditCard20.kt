package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WalletCreditCard20: ImageVector
    get() {
        if (_WalletCreditCard20 != null) {
            return _WalletCreditCard20!!
        }
        _WalletCreditCard20 = ImageVector.Builder(
            name = "WalletCreditCard20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 1.64f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.18f, -0.3f)
                lineToRelative(3.27f, 2.65f)
                curveToRelative(0.6f, 0.5f, 0.73f, 1.37f, 0.3f, 2f)
                horizontalLineToRelative(-1.23f)
                lineToRelative(0.4f, -0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -0.67f)
                lineTo(13.13f, 3.4f)
                lineTo(11.33f, 6f)
                horizontalLineToRelative(-1.2f)
                lineToRelative(2.22f, -3.23f)
                lineToRelative(-0.8f, -0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.73f, 0.1f)
                lineTo(8.18f, 6f)
                horizontalLineTo(6.96f)
                lineTo(10f, 1.64f)
                close()
                moveTo(13.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-9f, -7f)
                horizontalLineToRelative(2.17f)
                lineToRelative(-0.7f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-8f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                close()
                moveTo(4f, 14.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.5f, -0.09f)
                verticalLineToRelative(6.59f)
                close()
            }
        }.build()
        return _WalletCreditCard20!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard20: ImageVector? = null
