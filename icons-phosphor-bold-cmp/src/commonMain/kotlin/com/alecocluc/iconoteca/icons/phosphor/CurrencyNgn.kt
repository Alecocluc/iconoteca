package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyNgn: ImageVector
    get() {
        if (_CurrencyNgn != null) {
            return _CurrencyNgn!!
        }
        _CurrencyNgn = ImageVector.Builder(
            name = "CurrencyNgn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 116f)
                horizontalLineTo(204f)
                verticalLineTo(46f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(70f)
                horizontalLineTo(133.86f)
                lineTo(73.46f, 38.62f)
                arcTo(12f, 12f, 0f, false, false, 52f, 46f)
                verticalLineToRelative(70f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(52f)
                verticalLineToRelative(70f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(46.14f)
                lineToRelative(60.4f, 77.38f)
                arcTo(12f, 12f, 0f, false, false, 204f, 210f)
                verticalLineTo(140f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(76f, 116f)
                verticalLineTo(80.88f)
                lineTo(103.41f, 116f)
                close()
                moveToRelative(104f, 59.12f)
                lineTo(152.59f, 140f)
                horizontalLineTo(180f)
                close()
            }
        }.build()
        return _CurrencyNgn!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyNgn: ImageVector? = null
