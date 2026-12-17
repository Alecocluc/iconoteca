package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileSensorHi: ImageVector
    get() {
        if (_MobileSensorHi != null) {
            return _MobileSensorHi!!
        }
        _MobileSensorHi = ImageVector.Builder(
            name = "MobileSensorHi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(301f, 840f)
                quadTo(276.25f, 840f, 258.63f, 822.37f)
                quadTo(241f, 804.75f, 241f, 780f)
                lineTo(241f, 180f)
                quadTo(241f, 155.25f, 258.63f, 137.62f)
                quadTo(276.25f, 120f, 301f, 120f)
                lineTo(660f, 120f)
                quadTo(684.75f, 120f, 702.38f, 137.62f)
                quadTo(720f, 155.25f, 720f, 180f)
                lineTo(720f, 780f)
                quadTo(720f, 804.75f, 702.38f, 822.37f)
                quadTo(684.75f, 840f, 660f, 840f)
                lineTo(301f, 840f)
                close()
                moveTo(660f, 780f)
                lineTo(660f, 180f)
                lineTo(301f, 180f)
                lineTo(301f, 780f)
                lineTo(660f, 780f)
                close()
                moveTo(500f, 311f)
                quadTo(509f, 302f, 509f, 290f)
                quadTo(509f, 278f, 500f, 269f)
                quadTo(491f, 260f, 479f, 260f)
                quadTo(467f, 260f, 458f, 269f)
                quadTo(449f, 278f, 449f, 290f)
                quadTo(449f, 302f, 458f, 311f)
                quadTo(467f, 320f, 479f, 320f)
                quadTo(491f, 320f, 500f, 311f)
                close()
                moveTo(0f, 680f)
                lineTo(0f, 400f)
                lineTo(60f, 400f)
                lineTo(60f, 680f)
                lineTo(0f, 680f)
                close()
                moveTo(120f, 560f)
                lineTo(120f, 277f)
                lineTo(180f, 277f)
                lineTo(180f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(900f, 560f)
                lineTo(900f, 277f)
                lineTo(960f, 277f)
                lineTo(960f, 560f)
                lineTo(900f, 560f)
                close()
                moveTo(780f, 683f)
                lineTo(780f, 400f)
                lineTo(840f, 400f)
                lineTo(840f, 683f)
                lineTo(780f, 683f)
                close()
                moveTo(301f, 780f)
                lineTo(301f, 180f)
                lineTo(301f, 780f)
                close()
            }
        }.build()
        return _MobileSensorHi!!
    }

@Suppress("ObjectPropertyName")
private var _MobileSensorHi: ImageVector? = null
