package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobiledataArrows: ImageVector
    get() {
        if (_MobiledataArrows != null) {
            return _MobiledataArrows!!
        }
        _MobiledataArrows = ImageVector.Builder(
            name = "MobiledataArrows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318f, 382f)
                lineTo(378f, 382f)
                lineTo(378f, 724f)
                lineTo(457f, 645f)
                lineTo(500f, 688f)
                lineTo(348f, 840f)
                lineTo(196f, 688f)
                lineTo(239f, 645f)
                lineTo(318f, 724f)
                lineTo(318f, 382f)
                close()
                moveTo(631f, 589f)
                lineTo(571f, 589f)
                lineTo(571f, 236f)
                lineTo(492f, 315f)
                lineTo(449f, 272f)
                lineTo(601f, 120f)
                lineTo(753f, 272f)
                lineTo(710f, 315f)
                lineTo(631f, 236f)
                lineTo(631f, 589f)
                close()
            }
        }.build()
        return _MobiledataArrows!!
    }

@Suppress("ObjectPropertyName")
private var _MobiledataArrows: ImageVector? = null
