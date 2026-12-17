package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Equalizer: ImageVector
    get() {
        if (_Equalizer != null) {
            return _Equalizer!!
        }
        _Equalizer = ImageVector.Builder(
            name = "Equalizer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.5f, 779.44f)
                quadTo(160f, 758.87f, 160f, 730f)
                lineTo(160f, 550f)
                quadTo(160f, 521.12f, 180.59f, 500.56f)
                quadTo(201.18f, 480f, 230.09f, 480f)
                quadTo(259f, 480f, 279.5f, 500.56f)
                quadTo(300f, 521.12f, 300f, 550f)
                lineTo(300f, 730f)
                quadTo(300f, 758.87f, 279.41f, 779.44f)
                quadTo(258.82f, 800f, 229.91f, 800f)
                quadTo(201f, 800f, 180.5f, 779.44f)
                close()
                moveTo(479.91f, 800f)
                quadTo(451f, 800f, 430.5f, 779.44f)
                quadTo(410f, 758.87f, 410f, 730f)
                lineTo(410f, 230f)
                quadTo(410f, 201.12f, 430.59f, 180.56f)
                quadTo(451.18f, 160f, 480.09f, 160f)
                quadTo(509f, 160f, 529.5f, 180.56f)
                quadTo(550f, 201.12f, 550f, 230f)
                lineTo(550f, 730f)
                quadTo(550f, 758.87f, 529.41f, 779.44f)
                quadTo(508.82f, 800f, 479.91f, 800f)
                close()
                moveTo(680.5f, 779.44f)
                quadTo(660f, 758.87f, 660f, 730f)
                lineTo(660f, 430f)
                quadTo(660f, 401.12f, 680.59f, 380.56f)
                quadTo(701.18f, 360f, 730.09f, 360f)
                quadTo(759f, 360f, 779.5f, 380.56f)
                quadTo(800f, 401.12f, 800f, 430f)
                lineTo(800f, 730f)
                quadTo(800f, 758.87f, 779.41f, 779.44f)
                quadTo(758.82f, 800f, 729.91f, 800f)
                quadTo(701f, 800f, 680.5f, 779.44f)
                close()
            }
        }.build()
        return _Equalizer!!
    }

@Suppress("ObjectPropertyName")
private var _Equalizer: ImageVector? = null
