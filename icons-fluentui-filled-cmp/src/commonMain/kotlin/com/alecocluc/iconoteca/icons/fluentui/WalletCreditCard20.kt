package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WalletCreditCard20: ImageVector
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
                moveTo(12.18f, 1.34f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.18f, 0.3f)
                lineTo(6.96f, 6f)
                horizontalLineToRelative(1.22f)
                lineToRelative(2.64f, -3.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.73f, -0.1f)
                lineToRelative(0.8f, 0.66f)
                lineTo(10.12f, 6f)
                horizontalLineToRelative(1.22f)
                lineToRelative(1.8f, -2.6f)
                lineToRelative(1.68f, 1.37f)
                curveToRelative(0.2f, 0.16f, 0.24f, 0.46f, 0.1f, 0.67f)
                lineToRelative(-0.4f, 0.56f)
                horizontalLineToRelative(1.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.3f, -2.01f)
                lineToRelative(-3.26f, -2.65f)
                close()
                moveTo(4.5f, 5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.47f)
                lineToRelative(0.7f, -1f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(9f, 7f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _WalletCreditCard20!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard20: ImageVector? = null
