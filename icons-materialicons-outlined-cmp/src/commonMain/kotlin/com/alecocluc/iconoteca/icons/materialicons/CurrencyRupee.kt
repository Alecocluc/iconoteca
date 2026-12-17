package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CurrencyRupee: ImageVector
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
                moveTo(13.66f, 7f)
                curveToRelative(-0.56f, -1.18f, -1.76f, -2f, -3.16f, -2f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.26f)
                curveToRelative(0.48f, 0.58f, 0.84f, 1.26f, 1.05f, 2f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2.02f)
                curveToRelative(-0.25f, 2.8f, -2.61f, 5f, -5.48f, 5f)
                horizontalLineToRelative(-0.73f)
                lineToRelative(6.73f, 7f)
                horizontalLineToRelative(-2.77f)
                lineTo(7f, 14f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.76f, 0f, 3.22f, -1.3f, 3.46f, -3f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                horizontalLineToRelative(7.66f)
                close()
            }
        }.build()
        return _CurrencyRupee!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyRupee: ImageVector? = null
