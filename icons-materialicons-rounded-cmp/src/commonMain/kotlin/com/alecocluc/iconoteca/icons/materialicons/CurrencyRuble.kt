package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CurrencyRuble: ImageVector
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
                moveTo(8f, 21f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4.5f)
                curveToRelative(3.22f, 0f, 5.79f, -2.76f, 5.47f, -6.04f)
                curveTo(18.7f, 5.1f, 16.14f, 3f, 13.26f, 3f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(8f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(5.5f, -9f)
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
