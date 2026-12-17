package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CurrencyLira: ImageVector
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
                moveTo(9f, 8.76f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4.51f)
                lineTo(15f, 5f)
                verticalLineToRelative(2.36f)
                lineToRelative(-4f, 2.51f)
                lineToRelative(0.01f, 2.35f)
                lineTo(15f, 9.72f)
                verticalLineToRelative(2.36f)
                lineToRelative(-4f, 2.51f)
                verticalLineTo(19f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 3.87f, -3.13f, 7f, -7f, 7f)
                horizontalLineTo(9f)
                verticalLineToRelative(-5.16f)
                lineToRelative(-3f, 1.88f)
                verticalLineToRelative(-2.36f)
                lineToRelative(3f, -1.88f)
                verticalLineToRelative(-2.36f)
                lineTo(6f, 13f)
                verticalLineToRelative(-2.36f)
                lineToRelative(3f, -1.88f)
                close()
            }
        }.build()
        return _CurrencyLira!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyLira: ImageVector? = null
