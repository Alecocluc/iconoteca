package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyEur: ImageVector
    get() {
        if (_CurrencyEur != null) {
            return _CurrencyEur!!
        }
        _CurrencyEur = ImageVector.Builder(
            name = "CurrencyEur",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(187f, 195f)
                arcToRelative(4f, 4f, 0f, false, true, -0.31f, 5.65f)
                arcTo(76f, 76f, 0f, false, true, 60.11f, 148f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(60f)
                verticalLineTo(116f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(60.11f)
                arcTo(76f, 76f, 0f, false, true, 186.67f, 55.35f)
                arcToRelative(4f, 4f, 0f, true, true, -5.34f, 6f)
                arcTo(68f, 68f, 0f, false, false, 68.13f, 108f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(68f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(68.13f)
                arcToRelative(68f, 68f, 0f, false, false, 113.2f, 46.69f)
                arcTo(4f, 4f, 0f, false, true, 187f, 195f)
                close()
            }
        }.build()
        return _CurrencyEur!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEur: ImageVector? = null
