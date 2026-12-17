package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CurrencyLira: ImageVector
    get() {
        if (_CurrencyLira != null) {
            return _CurrencyLira!!
        }
        _CurrencyLira = ImageVector.Builder(
            name = "CurrencyLira",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 15.84f)
                lineToRelative(-1.47f, 0.92f)
                arcTo(0.998f, 0.998f, 0f, false, true, 6f, 15.91f)
                curveToRelative(0f, -0.34f, 0.18f, -0.66f, 0.47f, -0.85f)
                lineTo(9f, 13.48f)
                verticalLineToRelative(-2.36f)
                lineToRelative(-1.47f, 0.92f)
                arcTo(0.998f, 0.998f, 0f, false, true, 6f, 11.19f)
                curveToRelative(0f, -0.34f, 0.18f, -0.66f, 0.47f, -0.85f)
                lineTo(9f, 8.76f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(3.51f)
                lineToRelative(2.47f, -1.55f)
                arcToRelative(0.998f, 0.998f, 0f, false, true, 1.53f, 0.85f)
                curveToRelative(0f, 0.34f, -0.18f, 0.66f, -0.47f, 0.85f)
                lineTo(11f, 9.87f)
                lineToRelative(0.01f, 2.35f)
                lineToRelative(2.46f, -1.54f)
                arcToRelative(0.998f, 0.998f, 0f, false, true, 1.53f, 0.85f)
                curveToRelative(0f, 0.34f, -0.18f, 0.66f, -0.47f, 0.85f)
                lineTo(11f, 14.59f)
                verticalLineTo(19f)
                curveToRelative(2.47f, 0f, 4.52f, -1.79f, 4.93f, -4.15f)
                curveToRelative(0.08f, -0.49f, 0.49f, -0.85f, 0.98f, -0.85f)
                curveToRelative(0.61f, 0f, 1.09f, 0.54f, 1f, 1.14f)
                arcTo(7.003f, 7.003f, 0f, false, true, 11f, 21f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4.16f)
                close()
            }
        }.build()
        return _CurrencyLira!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyLira: ImageVector? = null
