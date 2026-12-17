package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StarRateHalf: ImageVector
    get() {
        if (_StarRateHalf != null) {
            return _StarRateHalf!!
        }
        _StarRateHalf = ImageVector.Builder(
            name = "StarRateHalf",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 249f)
                lineTo(480f, 573f)
                lineTo(617f, 677f)
                lineTo(562f, 504f)
                lineTo(688f, 422f)
                lineTo(537f, 422f)
                lineTo(480f, 249f)
                close()
                moveTo(233f, 840f)
                lineTo(326f, 536f)
                lineTo(80f, 360f)
                lineTo(384f, 360f)
                lineTo(480f, 40f)
                lineTo(576f, 360f)
                lineTo(880f, 360f)
                lineTo(634f, 536f)
                lineTo(727f, 840f)
                lineTo(480f, 652f)
                lineTo(233f, 840f)
                close()
            }
        }.build()
        return _StarRateHalf!!
    }

@Suppress("ObjectPropertyName")
private var _StarRateHalf: ImageVector? = null
