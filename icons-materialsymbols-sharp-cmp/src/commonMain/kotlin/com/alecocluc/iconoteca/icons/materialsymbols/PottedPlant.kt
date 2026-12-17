package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PottedPlant: ImageVector
    get() {
        if (_PottedPlant != null) {
            return _PottedPlant!!
        }
        _PottedPlant = ImageVector.Builder(
            name = "PottedPlant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(317f, 820f)
                lineTo(643f, 820f)
                lineTo(691f, 630f)
                lineTo(269f, 630f)
                lineTo(317f, 820f)
                close()
                moveTo(270f, 880f)
                lineTo(207f, 630f)
                lineTo(753f, 630f)
                lineTo(690f, 880f)
                lineTo(270f, 880f)
                close()
                moveTo(180f, 570f)
                lineTo(780f, 570f)
                lineTo(780f, 470f)
                lineTo(180f, 470f)
                lineTo(180f, 570f)
                close()
                moveTo(481f, 319f)
                quadTo(481f, 232f, 556f, 158.5f)
                quadTo(631f, 85f, 719f, 80f)
                quadTo(716f, 161f, 652f, 230.5f)
                quadTo(588f, 300f, 510f, 315f)
                lineTo(510f, 410f)
                lineTo(840f, 410f)
                lineTo(840f, 630f)
                lineTo(120f, 630f)
                lineTo(120f, 410f)
                lineTo(450f, 410f)
                lineTo(450f, 315f)
                quadTo(372f, 300f, 308.5f, 230.5f)
                quadTo(245f, 161f, 241f, 80f)
                quadTo(329f, 85f, 405f, 158f)
                quadTo(481f, 231f, 481f, 319f)
                close()
            }
        }.build()
        return _PottedPlant!!
    }

@Suppress("ObjectPropertyName")
private var _PottedPlant: ImageVector? = null
