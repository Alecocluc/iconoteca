package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WalletCreditCard16: ImageVector
    get() {
        if (_WalletCreditCard16 != null) {
            return _WalletCreditCard16!!
        }
        _WalletCreditCard16 = ImageVector.Builder(
            name = "WalletCreditCard16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.37f, 1.22f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0.15f)
                lineTo(5.05f, 5f)
                horizontalLineToRelative(1.29f)
                lineToRelative(2.4f, -3f)
                lineToRelative(0.76f, 0.62f)
                lineTo(7.57f, 5f)
                horizontalLineToRelative(1.3f)
                lineToRelative(1.41f, -1.74f)
                lineTo(12f, 4.66f)
                lineToRelative(-0.3f, 0.34f)
                horizontalLineToRelative(0.3f)
                curveToRelative(0.3f, 0f, 0.6f, 0.05f, 0.88f, 0.13f)
                arcToRelative(1f, 1f, 0f, false, false, -0.25f, -1.24f)
                lineTo(9.37f, 1.22f)
                close()
                moveTo(3f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.56f)
                lineToRelative(0.8f, -1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7.5f, 4.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _WalletCreditCard16!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard16: ImageVector? = null
