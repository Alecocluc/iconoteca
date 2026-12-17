package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DataArray: ImageVector
    get() {
        if (_DataArray != null) {
            return _DataArray!!
        }
        _DataArray = ImageVector.Builder(
            name = "DataArray",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(630f, 800f)
                quadTo(617.25f, 800f, 608.63f, 791.32f)
                quadTo(600f, 782.65f, 600f, 769.82f)
                quadTo(600f, 757f, 608.63f, 748.5f)
                quadTo(617.25f, 740f, 630f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 220f)
                lineTo(630f, 220f)
                quadTo(617.25f, 220f, 608.63f, 211.32f)
                quadTo(600f, 202.65f, 600f, 189.82f)
                quadTo(600f, 177f, 608.63f, 168.5f)
                quadTo(617.25f, 160f, 630f, 160f)
                lineTo(740f, 160f)
                quadTo(764.75f, 160f, 782.38f, 177.62f)
                quadTo(800f, 195.25f, 800f, 220f)
                lineTo(800f, 740f)
                quadTo(800f, 764.75f, 782.38f, 782.37f)
                quadTo(764.75f, 800f, 740f, 800f)
                lineTo(630f, 800f)
                close()
                moveTo(220f, 800f)
                quadTo(195.25f, 800f, 177.63f, 782.37f)
                quadTo(160f, 764.75f, 160f, 740f)
                lineTo(160f, 220f)
                quadTo(160f, 195.25f, 177.63f, 177.62f)
                quadTo(195.25f, 160f, 220f, 160f)
                lineTo(330f, 160f)
                quadTo(342.75f, 160f, 351.38f, 168.68f)
                quadTo(360f, 177.35f, 360f, 190.18f)
                quadTo(360f, 203f, 351.38f, 211.5f)
                quadTo(342.75f, 220f, 330f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 740f)
                lineTo(330f, 740f)
                quadTo(342.75f, 740f, 351.38f, 748.68f)
                quadTo(360f, 757.35f, 360f, 770.18f)
                quadTo(360f, 783f, 351.38f, 791.5f)
                quadTo(342.75f, 800f, 330f, 800f)
                lineTo(220f, 800f)
                close()
            }
        }.build()
        return _DataArray!!
    }

@Suppress("ObjectPropertyName")
private var _DataArray: ImageVector? = null
