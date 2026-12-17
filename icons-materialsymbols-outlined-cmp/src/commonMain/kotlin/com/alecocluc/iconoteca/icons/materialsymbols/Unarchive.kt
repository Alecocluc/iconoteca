package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Unarchive: ImageVector
    get() {
        if (_Unarchive != null) {
            return _Unarchive!!
        }
        _Unarchive = ImageVector.Builder(
            name = "Unarchive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 379f)
                lineTo(324f, 535f)
                lineTo(364f, 575f)
                lineTo(450f, 489f)
                lineTo(450f, 690f)
                lineTo(510f, 690f)
                lineTo(510f, 489f)
                lineTo(596f, 575f)
                lineTo(636f, 535f)
                lineTo(480f, 379f)
                close()
                moveTo(180f, 286f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 286f)
                lineTo(180f, 286f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 251f)
                quadTo(120f, 241.12f, 123f, 231.94f)
                quadTo(126f, 222.76f, 132f, 215f)
                lineTo(184f, 144f)
                quadTo(192f, 133f, 204.94f, 126.5f)
                quadTo(217.88f, 120f, 232f, 120f)
                lineTo(727f, 120f)
                quadTo(741.12f, 120f, 754.06f, 126.5f)
                quadTo(767f, 133f, 775f, 144f)
                lineTo(828f, 215f)
                quadTo(834f, 222.76f, 837f, 231.94f)
                quadTo(840f, 241.12f, 840f, 251f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(197f, 226f)
                lineTo(762f, 226f)
                lineTo(725.59f, 180f)
                lineTo(233f, 180f)
                lineTo(197f, 226f)
                close()
                moveTo(480f, 533f)
                close()
            }
        }.build()
        return _Unarchive!!
    }

@Suppress("ObjectPropertyName")
private var _Unarchive: ImageVector? = null
