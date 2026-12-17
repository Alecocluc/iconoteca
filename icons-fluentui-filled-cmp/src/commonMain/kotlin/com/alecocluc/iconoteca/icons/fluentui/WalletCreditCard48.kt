package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WalletCreditCard48: ImageVector
    get() {
        if (_WalletCreditCard48 != null) {
            return _WalletCreditCard48!!
        }
        _WalletCreditCard48 = ImageVector.Builder(
            name = "WalletCreditCard48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.88f, 14f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(1.75f, -2.24f)
                curveToRelative(0.16f, -0.2f, 0.13f, -0.5f, -0.08f, -0.65f)
                lineToRelative(-4.01f, -3.14f)
                lineTo(29.66f, 14f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(5.9f, -7.57f)
                lineToRelative(-2.34f, -1.83f)
                arcToRelative(0.46f, 0.46f, 0f, false, false, -0.65f, 0.08f)
                lineTo(22.12f, 14f)
                horizontalLineToRelative(-3.16f)
                lineToRelative(8.47f, -10.86f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, 4.16f, -0.51f)
                lineToRelative(8.33f, 6.5f)
                curveToRelative(1.3f, 1.01f, 1.52f, 2.88f, 0.51f, 4.17f)
                lineToRelative(-0.55f, 0.7f)
                close()
                moveTo(17.6f, 12.5f)
                lineToRelative(1.96f, -2.5f)
                horizontalLineTo(9.25f)
                arcTo(4.25f, 4.25f, 0f, false, false, 5f, 14.25f)
                verticalLineToRelative(21.5f)
                curveTo(5f, 39.2f, 7.8f, 42f, 11.25f, 42f)
                horizontalLineToRelative(25.5f)
                curveTo(40.2f, 42f, 43f, 39.2f, 43f, 35.75f)
                verticalLineToRelative(-13.5f)
                curveTo(43f, 18.8f, 40.2f, 16f, 36.75f, 16f)
                horizontalLineTo(9.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                horizontalLineToRelative(8.34f)
                close()
                moveTo(32.25f, 28f)
                horizontalLineToRelative(4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _WalletCreditCard48!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard48: ImageVector? = null
