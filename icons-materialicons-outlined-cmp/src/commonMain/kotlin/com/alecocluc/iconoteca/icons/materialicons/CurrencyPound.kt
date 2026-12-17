package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CurrencyPound: ImageVector
    get() {
        if (_CurrencyPound != null) {
            return _CurrencyPound!!
        }
        _CurrencyPound = ImageVector.Builder(
            name = "CurrencyPound",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 21f)
                curveToRelative(1.93f, 0f, 3.62f, -1.17f, 4f, -3f)
                lineToRelative(-1.75f, -0.88f)
                curveTo(16f, 18.21f, 15.33f, 19f, 14f, 19f)
                horizontalLineTo(9.1f)
                curveToRelative(0.83f, -1f, 1.5f, -2.34f, 1.5f, -4f)
                curveToRelative(0f, -0.35f, -0.03f, -0.69f, -0.08f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9.82f)
                curveTo(9f, 10.42f, 8f, 9.6f, 8f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 6.78f, -1.22f)
                lineTo(16.63f, 6f)
                curveToRelative(-0.8f, -2.05f, -2.79f, -3.5f, -5.13f, -3.5f)
                curveTo(8.46f, 2.5f, 6f, 4.96f, 6f, 8f)
                curveToRelative(0f, 1.78f, 0.79f, 2.9f, 1.49f, 4f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.47f)
                curveToRelative(0.08f, 0.31f, 0.13f, 0.64f, 0.13f, 1f)
                curveToRelative(0f, 2.7f, -2.6f, 4f, -2.6f, 4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _CurrencyPound!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyPound: ImageVector? = null
