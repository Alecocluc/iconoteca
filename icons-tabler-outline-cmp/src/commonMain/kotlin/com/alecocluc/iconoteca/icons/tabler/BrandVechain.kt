package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.BrandVechain: ImageVector
    get() {
        if (_BrandVechain != null) {
            return _BrandVechain!!
        }
        _BrandVechain = ImageVector.Builder(
            name = "BrandVechain",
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
                moveTo(20f, 4f)
                lineToRelative(-8f, 16f)
                lineToRelative(-8f, -16f)
                horizontalLineToRelative(2.028f)
                arcToRelative(4f, 4f, 0f, false, true, 3.578f, 2.211f)
                lineToRelative(2.894f, 5.789f)
            }
        }.build()
        return _BrandVechain!!
    }

@Suppress("ObjectPropertyName")
private var _BrandVechain: ImageVector? = null
