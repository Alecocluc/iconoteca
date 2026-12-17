package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CurrencyRuble: ImageVector
    get() {
        if (_CurrencyRuble != null) {
            return _CurrencyRuble!!
        }
        _CurrencyRuble = ImageVector.Builder(
            name = "CurrencyRuble",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                horizontalLineTo(7f)
                verticalLineToRelative(9f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4.5f)
                curveToRelative(3.04f, 0f, 5.5f, -2.46f, 5.5f, -5.5f)
                reflectiveCurveTo(16.54f, 3f, 13.5f, 3f)
                close()
                moveToRelative(0f, 9f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                horizontalLineToRelative(4.5f)
                curveTo(15.43f, 5f, 17f, 6.57f, 17f, 8.5f)
                reflectiveCurveTo(15.43f, 12f, 13.5f, 12f)
                close()
            }
        }.build()
        return _CurrencyRuble!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRuble: ImageVector? = null
