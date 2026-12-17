package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.BrandDeviantart: ImageVector
    get() {
        if (_BrandDeviantart != null) {
            return _BrandDeviantart!!
        }
        _BrandDeviantart = ImageVector.Builder(
            name = "BrandDeviantart",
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
                moveTo(18f, 3f)
                verticalLineToRelative(4f)
                lineToRelative(-3.857f, 6f)
                horizontalLineToRelative(3.857f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-6.429f)
                lineToRelative(-2.571f, 4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-4f)
                lineToRelative(3.857f, -6f)
                horizontalLineToRelative(-3.857f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(6.429f)
                lineToRelative(2.571f, -4f)
                lineToRelative(3f, 0f)
            }
        }.build()
        return _BrandDeviantart!!
    }

@Suppress("ObjectPropertyName")
private var _BrandDeviantart: ImageVector? = null
