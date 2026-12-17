package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CurrencyYuan: ImageVector
    get() {
        if (_CurrencyYuan != null) {
            return _CurrencyYuan!!
        }
        _CurrencyYuan = ImageVector.Builder(
            name = "CurrencyYuan",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.28f, 12f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-7f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4.72f)
                lineTo(5f, 3f)
                horizontalLineToRelative(2.37f)
                lineTo(12f, 10.29f)
                lineTo(16.63f, 3f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _CurrencyYuan!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyYuan: ImageVector? = null
