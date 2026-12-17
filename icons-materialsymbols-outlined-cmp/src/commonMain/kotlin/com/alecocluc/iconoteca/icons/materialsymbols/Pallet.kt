package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Pallet: ImageVector
    get() {
        if (_Pallet != null) {
            return _Pallet!!
        }
        _Pallet = ImageVector.Builder(
            name = "Pallet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 800f)
                lineTo(880f, 800f)
                lineTo(880f, 880f)
                lineTo(800f, 880f)
                lineTo(800f, 840f)
                lineTo(520f, 840f)
                lineTo(520f, 880f)
                lineTo(440f, 880f)
                lineTo(440f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(230f, 640f)
                quadTo(217.25f, 640f, 208.63f, 631.37f)
                quadTo(200f, 622.75f, 200f, 610f)
                lineTo(200f, 110f)
                quadTo(200f, 97.25f, 208.63f, 88.62f)
                quadTo(217.25f, 80f, 230f, 80f)
                lineTo(730f, 80f)
                quadTo(742.75f, 80f, 751.38f, 88.62f)
                quadTo(760f, 97.25f, 760f, 110f)
                lineTo(760f, 620f)
                quadTo(760f, 628.5f, 754.25f, 634.25f)
                quadTo(748.5f, 640f, 740f, 640f)
                lineTo(230f, 640f)
                close()
                moveTo(240f, 600f)
                lineTo(720f, 600f)
                lineTo(720f, 120f)
                lineTo(240f, 120f)
                lineTo(240f, 600f)
                close()
                moveTo(360f, 300f)
                lineTo(600f, 300f)
                lineTo(600f, 260f)
                lineTo(360f, 260f)
                lineTo(360f, 300f)
                close()
                moveTo(240f, 600f)
                lineTo(240f, 120f)
                lineTo(240f, 600f)
                close()
            }
        }.build()
        return _Pallet!!
    }

@Suppress("ObjectPropertyName")
private var _Pallet: ImageVector? = null
