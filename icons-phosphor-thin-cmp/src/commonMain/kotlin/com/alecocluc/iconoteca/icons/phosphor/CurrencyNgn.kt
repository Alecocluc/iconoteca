package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyNgn: ImageVector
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
                moveTo(216f, 140f)
                horizontalLineTo(196f)
                verticalLineTo(116f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(196f)
                verticalLineTo(46f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(62f)
                horizontalLineTo(117.46f)
                lineTo(67.15f, 43.54f)
                arcTo(4f, 4f, 0f, false, false, 60f, 46f)
                verticalLineToRelative(62f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(60f)
                verticalLineToRelative(24f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(60f)
                verticalLineToRelative(62f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(148f)
                horizontalLineToRelative(70.54f)
                lineToRelative(50.31f, 64.46f)
                arcTo(4f, 4f, 0f, false, false, 192f, 214f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 1.3f, -0.22f)
                arcTo(4f, 4f, 0f, false, false, 196f, 210f)
                verticalLineTo(148f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-28f, -24f)
                verticalLineToRelative(24f)
                horizontalLineTo(142.44f)
                lineToRelative(-18.73f, -24f)
                close()
                moveTo(68f, 57.63f)
                lineTo(107.32f, 108f)
                horizontalLineTo(68f)
                close()
                moveTo(68f, 140f)
                verticalLineTo(116f)
                horizontalLineToRelative(45.56f)
                lineToRelative(18.73f, 24f)
                close()
                moveToRelative(120f, 58.37f)
                lineTo(148.68f, 148f)
                horizontalLineTo(188f)
                close()
            }
        }.build()
        return _CurrencyNgn!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyNgn: ImageVector? = null
