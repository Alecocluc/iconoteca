package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WalletCreditCard28: ImageVector
    get() {
        if (_WalletCreditCard28 != null) {
            return _WalletCreditCard28!!
        }
        _WalletCreditCard28 = ImageVector.Builder(
            name = "WalletCreditCard28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.9f, 8.5f)
                horizontalLineToRelative(-1.96f)
                lineToRelative(1.04f, -1.23f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.03f, -0.35f)
                lineToRelative(-2.56f, -2.15f)
                lineToRelative(-3.13f, 3.73f)
                horizontalLineTo(14.3f)
                lineToRelative(3.94f, -4.7f)
                lineToRelative(-0.89f, -0.74f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.35f, 0.03f)
                lineTo(12.46f, 8.5f)
                horizontalLineTo(10.5f)
                lineToRelative(5.35f, -6.37f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.46f, -0.22f)
                lineToRelative(4.6f, 3.86f)
                curveToRelative(0.74f, 0.62f, 0.84f, 1.72f, 0.22f, 2.46f)
                lineToRelative(-0.23f, 0.27f)
                close()
                moveTo(5.5f, 6f)
                horizontalLineToRelative(5.79f)
                lineToRelative(-1.26f, 1.5f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(15.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 13.25f)
                verticalLineToRelative(8f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 6f)
                close()
                moveTo(18f, 17.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _WalletCreditCard28!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard28: ImageVector? = null
