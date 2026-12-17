package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.CoinMonero: ImageVector
    get() {
        if (_CoinMonero != null) {
            return _CoinMonero!!
        }
        _CoinMonero = ImageVector.Builder(
            name = "CoinMonero",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 12f)
                arcToRelative(9f, 9f, 0f, true, false, 18f, 0f)
                arcToRelative(9f, 9f, 0f, true, false, -18f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(4f, 16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-7f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(4f)
            }
        }.build()
        return _CoinMonero!!
    }

@Suppress("ObjectPropertyName")
private var _CoinMonero: ImageVector? = null
