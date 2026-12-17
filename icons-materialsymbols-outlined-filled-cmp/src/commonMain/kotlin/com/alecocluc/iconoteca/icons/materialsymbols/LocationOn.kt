package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocationOn: ImageVector
    get() {
        if (_LocationOn != null) {
            return _LocationOn!!
        }
        _LocationOn = ImageVector.Builder(
            name = "LocationOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(529.5f, 449.41f)
                quadTo(550f, 428.82f, 550f, 399.91f)
                quadTo(550f, 371f, 529.41f, 350.5f)
                quadTo(508.82f, 330f, 479.91f, 330f)
                quadTo(451f, 330f, 430.5f, 350.59f)
                quadTo(410f, 371.18f, 410f, 400.09f)
                quadTo(410f, 429f, 430.59f, 449.5f)
                quadTo(451.18f, 470f, 480.09f, 470f)
                quadTo(509f, 470f, 529.5f, 449.41f)
                close()
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
            }
        }.build()
        return _LocationOn!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOn: ImageVector? = null
