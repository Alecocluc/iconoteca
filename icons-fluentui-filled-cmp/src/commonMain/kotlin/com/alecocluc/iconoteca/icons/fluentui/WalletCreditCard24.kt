package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WalletCreditCard24: ImageVector
    get() {
        if (_WalletCreditCard24 != null) {
            return _WalletCreditCard24!!
        }
        _WalletCreditCard24 = ImageVector.Builder(
            name = "WalletCreditCard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.36f, 2.6f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.36f, -0.04f)
                lineToRelative(0.92f, 0.81f)
                lineTo(12.74f, 7f)
                horizontalLineToRelative(1.92f)
                lineToRelative(2.1f, -2.63f)
                lineToRelative(1.66f, 1.45f)
                curveToRelative(0.1f, 0.1f, 0.11f, 0.25f, 0.02f, 0.35f)
                lineToRelative(-0.69f, 0.83f)
                horizontalLineToRelative(1.95f)
                curveToRelative(0.5f, -0.72f, 0.38f, -1.71f, -0.3f, -2.3f)
                lineToRelative(-3.69f, -3.26f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.53f, 0.23f)
                lineTo(8.98f, 7f)
                horizontalLineToRelative(1.9f)
                lineToRelative(3.48f, -4.4f)
                close()
                moveTo(5.25f, 6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-12f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(7.25f)
                curveTo(3f, 6.01f, 4f, 5f, 5.25f, 5f)
                horizontalLineToRelative(4.32f)
                lineToRelative(-1.2f, 1.5f)
                horizontalLineTo(5.26f)
                close()
                moveToRelative(10.25f, 8.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _WalletCreditCard24!!
    }

@Suppress("ObjectPropertyName")
private var _WalletCreditCard24: ImageVector? = null
