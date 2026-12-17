package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VerticalShades: ImageVector
    get() {
        if (_VerticalShades != null) {
            return _VerticalShades!!
        }
        _VerticalShades = ImageVector.Builder(
            name = "VerticalShades",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 840f)
                quadTo(97.25f, 840f, 88.63f, 831.32f)
                quadTo(80f, 822.65f, 80f, 809.82f)
                quadTo(80f, 797f, 88.63f, 788.5f)
                quadTo(97.25f, 780f, 110f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 180f)
                quadTo(160f, 155.25f, 177.63f, 137.62f)
                quadTo(195.25f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764.75f, 120f, 782.38f, 137.62f)
                quadTo(800f, 155.25f, 800f, 180f)
                lineTo(800f, 780f)
                lineTo(850f, 780f)
                quadTo(862.75f, 780f, 871.38f, 788.68f)
                quadTo(880f, 797.35f, 880f, 810.18f)
                quadTo(880f, 823f, 871.38f, 831.5f)
                quadTo(862.75f, 840f, 850f, 840f)
                lineTo(110f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(325f, 780f)
                lineTo(325f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
                moveTo(385f, 780f)
                lineTo(575f, 780f)
                lineTo(575f, 180f)
                lineTo(385f, 180f)
                lineTo(385f, 780f)
                close()
                moveTo(635f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(635f, 180f)
                lineTo(635f, 780f)
                close()
                moveTo(220f, 780f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
                moveTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(740f, 780f)
                close()
            }
        }.build()
        return _VerticalShades!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalShades: ImageVector? = null
