package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WalletCreditCard28: ImageVector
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
                moveTo(20.94f, 8.5f)
                horizontalLineToRelative(1.96f)
                lineToRelative(0.23f, -0.27f)
                curveToRelative(0.62f, -0.74f, 0.52f, -1.84f, -0.22f, -2.46f)
                lineToRelative(-4.6f, -3.86f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.46f, 0.22f)
                lineTo(10.5f, 8.5f)
                horizontalLineToRelative(1.96f)
                lineTo(17f, 3.09f)
                curveToRelative(0.09f, -0.1f, 0.24f, -0.12f, 0.35f, -0.03f)
                lineToRelative(0.89f, 0.74f)
                lineToRelative(-3.94f, 4.7f)
                horizontalLineToRelative(1.96f)
                lineToRelative(3.13f, -3.73f)
                lineToRelative(2.56f, 2.15f)
                curveToRelative(0.1f, 0.08f, 0.12f, 0.24f, 0.03f, 0.35f)
                lineTo(20.94f, 8.5f)
                close()
                moveToRelative(-2.19f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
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
                moveToRelative(-1f, 4.8f)
                verticalLineToRelative(10.45f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.36f, 0f, -0.7f, -0.07f, -1f, -0.2f)
                close()
            }
        }.build()
        return _WalletCreditCard28!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard28: ImageVector? = null
