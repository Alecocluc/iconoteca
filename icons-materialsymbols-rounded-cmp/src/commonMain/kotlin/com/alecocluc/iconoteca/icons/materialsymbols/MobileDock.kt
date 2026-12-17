package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileDock: ImageVector
    get() {
        if (_MobileDock != null) {
            return _MobileDock!!
        }
        _MobileDock = ImageVector.Builder(
            name = "MobileDock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 700f)
                lineTo(660f, 100f)
                lineTo(301f, 100f)
                lineTo(301f, 700f)
                lineTo(660f, 700f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(301f, 700f)
                lineTo(301f, 100f)
                lineTo(301f, 700f)
                close()
                moveTo(301f, 760f)
                quadTo(276.25f, 760f, 258.63f, 742.37f)
                quadTo(241f, 724.75f, 241f, 700f)
                lineTo(241f, 100f)
                quadTo(241f, 75.25f, 258.63f, 57.62f)
                quadTo(276.25f, 40f, 301f, 40f)
                lineTo(660f, 40f)
                quadTo(684.75f, 40f, 702.38f, 57.62f)
                quadTo(720f, 75.25f, 720f, 100f)
                lineTo(720f, 206f)
                quadTo(735f, 208f, 743.5f, 220.58f)
                quadTo(752f, 233.16f, 752f, 249f)
                lineTo(752f, 303f)
                quadTo(752f, 319.23f, 743.5f, 332.11f)
                quadTo(735f, 345f, 720f, 347f)
                lineTo(720f, 700f)
                quadTo(720f, 724.75f, 702.38f, 742.37f)
                quadTo(684.75f, 760f, 660f, 760f)
                lineTo(301f, 760f)
                close()
                moveTo(350f, 910f)
                quadTo(337.25f, 910f, 328.63f, 901.32f)
                quadTo(320f, 892.65f, 320f, 879.82f)
                quadTo(320f, 867f, 328.63f, 858.5f)
                quadTo(337.25f, 850f, 350f, 850f)
                lineTo(610f, 850f)
                quadTo(622.75f, 850f, 631.38f, 858.68f)
                quadTo(640f, 867.35f, 640f, 880.18f)
                quadTo(640f, 893f, 631.38f, 901.5f)
                quadTo(622.75f, 910f, 610f, 910f)
                lineTo(350f, 910f)
                close()
            }
        }.build()
        return _MobileDock!!
    }

@Suppress("ObjectPropertyName")
private var _MobileDock: ImageVector? = null
