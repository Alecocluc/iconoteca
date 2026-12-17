package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CurrencyFranc: ImageVector
    get() {
        if (_CurrencyFranc != null) {
            return _CurrencyFranc!!
        }
        _CurrencyFranc = ImageVector.Builder(
            name = "CurrencyFranc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(13f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _CurrencyFranc!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyFranc: ImageVector? = null
