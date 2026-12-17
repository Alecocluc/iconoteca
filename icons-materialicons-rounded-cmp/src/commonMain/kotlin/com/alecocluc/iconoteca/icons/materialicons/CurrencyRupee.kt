package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CurrencyRupee: ImageVector
    get() {
        if (_CurrencyRupee != null) {
            return _CurrencyRupee!!
        }
        _CurrencyRupee = ImageVector.Builder(
            name = "CurrencyRupee",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 14f)
                horizontalLineToRelative(-0.73f)
                lineToRelative(5.1f, 5.31f)
                curveToRelative(0.61f, 0.64f, 0.16f, 1.69f, -0.72f, 1.69f)
                curveToRelative(-0.27f, 0f, -0.53f, -0.11f, -0.72f, -0.31f)
                lineTo(7.4f, 14.41f)
                curveToRelative(-0.26f, -0.26f, -0.4f, -0.62f, -0.4f, -0.98f)
                curveToRelative(0f, -0.79f, 0.64f, -1.43f, 1.43f, -1.43f)
                horizontalLineToRelative(2.07f)
                curveToRelative(1.76f, 0f, 3.22f, -1.3f, 3.46f, -3f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6.66f)
                curveToRelative(-0.56f, -1.18f, -1.76f, -2f, -3.16f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(10f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-2.26f)
                curveToRelative(0.48f, 0.58f, 0.84f, 1.26f, 1.05f, 2f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-1.02f)
                curveToRelative(-0.26f, 2.8f, -2.62f, 5f, -5.48f, 5f)
                close()
            }
        }.build()
        return _CurrencyRupee!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRupee: ImageVector? = null
