package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HouseSiding: ImageVector
    get() {
        if (_HouseSiding != null) {
            return _HouseSiding!!
        }
        _HouseSiding = ImageVector.Builder(
            name = "HouseSiding",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 840f)
                lineTo(201f, 408f)
                lineTo(76f, 503f)
                lineTo(40f, 456f)
                lineTo(480f, 120f)
                lineTo(920f, 456f)
                lineTo(883f, 503f)
                lineTo(758f, 407f)
                lineTo(758f, 840f)
                lineTo(698f, 840f)
                lineTo(698f, 720f)
                lineTo(261f, 720f)
                lineTo(261f, 840f)
                lineTo(201f, 840f)
                close()
                moveTo(261f, 500f)
                lineTo(698f, 500f)
                lineTo(698f, 400f)
                lineTo(261f, 400f)
                lineTo(261f, 500f)
                close()
                moveTo(261f, 660f)
                lineTo(698f, 660f)
                lineTo(698f, 560f)
                lineTo(261f, 560f)
                lineTo(261f, 660f)
                close()
                moveTo(290f, 340f)
                lineTo(670f, 340f)
                lineTo(480f, 195f)
                lineTo(290f, 340f)
                close()
            }
        }.build()
        return _HouseSiding!!
    }

@Suppress("ObjectPropertyName")
private var _HouseSiding: ImageVector? = null
