package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CurrencyYuan: ImageVector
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
                moveTo(12f, 21f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-6f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3.72f)
                lineTo(5.98f, 4.54f)
                arcTo(0.998f, 0.998f, 0f, false, true, 6.82f, 3f)
                curveToRelative(0.34f, 0f, 0.66f, 0.17f, 0.84f, 0.46f)
                lineTo(12f, 10.29f)
                lineToRelative(4.34f, -6.83f)
                curveToRelative(0.18f, -0.29f, 0.5f, -0.46f, 0.84f, -0.46f)
                curveToRelative(0.79f, 0f, 1.27f, 0.87f, 0.84f, 1.54f)
                lineTo(13.28f, 12f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _CurrencyYuan!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyYuan: ImageVector? = null
