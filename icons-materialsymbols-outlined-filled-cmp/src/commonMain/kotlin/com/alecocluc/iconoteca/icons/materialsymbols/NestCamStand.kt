package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestCamStand: ImageVector
    get() {
        if (_NestCamStand != null) {
            return _NestCamStand!!
        }
        _NestCamStand = ImageVector.Builder(
            name = "NestCamStand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 840f)
                quadTo(205f, 840f, 181f, 813.5f)
                quadTo(157f, 787f, 160f, 752f)
                lineTo(184f, 472f)
                quadTo(189f, 397f, 228.5f, 336f)
                quadTo(268f, 275f, 330f, 240f)
                lineTo(330f, 400f)
                quadTo(330f, 463f, 373.5f, 506.5f)
                quadTo(417f, 550f, 480f, 550f)
                quadTo(543f, 550f, 586.5f, 506.5f)
                quadTo(630f, 463f, 630f, 400f)
                lineTo(630f, 240f)
                quadTo(692f, 275f, 731.5f, 336f)
                quadTo(771f, 397f, 776f, 472f)
                lineTo(800f, 756f)
                quadTo(803f, 791f, 779f, 815.5f)
                quadTo(755f, 840f, 720f, 840f)
                lineTo(240f, 840f)
                close()
                moveTo(416f, 464f)
                quadTo(390f, 438f, 390f, 400f)
                lineTo(390f, 240f)
                quadTo(390f, 202f, 416f, 176f)
                quadTo(442f, 150f, 480f, 150f)
                quadTo(518f, 150f, 544f, 176f)
                quadTo(570f, 202f, 570f, 240f)
                lineTo(570f, 400f)
                quadTo(570f, 438f, 544f, 464f)
                quadTo(518f, 490f, 480f, 490f)
                quadTo(442f, 490f, 416f, 464f)
                close()
            }
        }.build()
        return _NestCamStand!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamStand: ImageVector? = null
