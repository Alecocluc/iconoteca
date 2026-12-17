package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AccountBalanceWallet: ImageVector
    get() {
        if (_AccountBalanceWallet != null) {
            return _AccountBalanceWallet!!
        }
        _AccountBalanceWallet = ImageVector.Builder(
            name = "AccountBalanceWallet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 18f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                verticalLineTo(3f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(3f)
                horizontalLineTo(10f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-9f, -2f)
                horizontalLineToRelative(10f)
                verticalLineTo(8f)
                horizontalLineTo(12f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(4f, -2.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _AccountBalanceWallet!!
    }

@Suppress("ObjectPropertyName")
private var _AccountBalanceWallet: ImageVector? = null
