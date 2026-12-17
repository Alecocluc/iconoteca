package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.BrandStellar: ImageVector
    get() {
        if (_BrandStellar != null) {
            return _BrandStellar!!
        }
        _BrandStellar = ImageVector.Builder(
            name = "BrandStellar",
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
                moveTo(21f, 6f)
                lineToRelative(-17f, 7f)
                verticalLineToRelative(-1f)
                curveToRelative(-0.004f, -1.259f, 0.234f, -2.5f, 0.81f, -3.62f)
                curveToRelative(1.363f, -2.686f, 4.178f, -4.378f, 7.19f, -4.38f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.61f, 0.46f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9.38f, 19.54f)
                arcToRelative(8f, 8f, 0f, false, false, 9.81f, -3.92f)
                curveToRelative(0.576f, -1.12f, 0.814f, -2.361f, 0.81f, -3.62f)
                verticalLineToRelative(-1f)
                lineToRelative(-17f, 7f)
            }
        }.build()
        return _BrandStellar!!
    }

@Suppress("ObjectPropertyName")
private var _BrandStellar: ImageVector? = null
