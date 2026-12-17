package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VerticalShades: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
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
