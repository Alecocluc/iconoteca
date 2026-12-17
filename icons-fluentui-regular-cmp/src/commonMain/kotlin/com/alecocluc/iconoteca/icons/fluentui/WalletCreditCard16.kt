package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WalletCreditCard16: ImageVector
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
                moveTo(7.95f, 1.37f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -0.15f)
                lineToRelative(3.26f, 2.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0.25f, 1.24f)
                arcTo(3f, 3f, 0f, false, false, 12f, 5f)
                horizontalLineToRelative(-0.3f)
                lineToRelative(0.3f, -0.34f)
                lineToRelative(-1.72f, -1.4f)
                lineTo(8.86f, 5f)
                horizontalLineTo(7.57f)
                lineTo(9.5f, 2.62f)
                lineTo(8.74f, 2f)
                lineToRelative(-2.4f, 3f)
                horizontalLineTo(5.06f)
                lineToRelative(2.9f, -3.63f)
                close()
                moveTo(10.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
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
                moveToRelative(0f, 6f)
                verticalLineTo(6.91f)
                curveToRelative(0.16f, 0.06f, 0.32f, 0.09f, 0.5f, 0.09f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                close()
            }
        }.build()
        return _WalletCreditCard16!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard16: ImageVector? = null
