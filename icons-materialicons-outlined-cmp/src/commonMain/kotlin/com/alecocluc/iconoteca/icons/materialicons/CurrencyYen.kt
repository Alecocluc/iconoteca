package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CurrencyYen: ImageVector
    get() {
        if (_CurrencyYen != null) {
            return _CurrencyYen!!
        }
        _CurrencyYen = ImageVector.Builder(
            name = "CurrencyYen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.92f, 11f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4.08f)
                lineTo(5f, 3f)
                horizontalLineToRelative(2.37f)
                lineTo(12f, 10.29f)
                lineTo(16.63f, 3f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _CurrencyYen!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyYen: ImageVector? = null
