package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FitnessCenter: ImageVector
    get() {
        if (_FitnessCenter != null) {
            return _FitnessCenter!!
        }
        _FitnessCenter = ImageVector.Builder(
            name = "FitnessCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(550f, 876f)
                lineTo(508f, 834f)
                lineTo(650f, 692f)
                lineTo(268f, 310f)
                lineTo(126f, 452f)
                lineTo(84f, 410f)
                lineTo(140f, 352f)
                lineTo(84f, 296f)
                lineTo(169f, 211f)
                lineTo(127f, 169f)
                lineTo(169f, 127f)
                lineTo(212f, 168f)
                lineTo(296f, 84f)
                lineTo(352f, 140f)
                lineTo(410f, 84f)
                lineTo(452f, 126f)
                lineTo(310f, 268f)
                lineTo(692f, 650f)
                lineTo(834f, 508f)
                lineTo(876f, 550f)
                lineTo(820f, 608f)
                lineTo(876f, 664f)
                lineTo(790f, 750f)
                lineTo(832f, 792f)
                lineTo(790f, 834f)
                lineTo(748f, 792f)
                lineTo(664f, 876f)
                lineTo(608f, 820f)
                lineTo(550f, 876f)
                close()
            }
        }.build()
        return _FitnessCenter!!
    }

@Suppress("ObjectPropertyName")
private var _FitnessCenter: ImageVector? = null
