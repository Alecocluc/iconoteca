package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StackedInbox: ImageVector
    get() {
        if (_StackedInbox != null) {
            return _StackedInbox!!
        }
        _StackedInbox = ImageVector.Builder(
            name = "StackedInbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 720f)
                quadTo(186f, 720f, 168f, 702f)
                quadTo(150f, 684f, 150f, 660f)
                lineTo(150f, 180f)
                quadTo(150f, 156f, 168f, 138f)
                quadTo(186f, 120f, 210f, 120f)
                lineTo(870f, 120f)
                quadTo(894f, 120f, 912f, 138f)
                quadTo(930f, 156f, 930f, 180f)
                lineTo(930f, 660f)
                quadTo(930f, 684f, 912f, 702f)
                quadTo(894f, 720f, 870f, 720f)
                lineTo(210f, 720f)
                close()
                moveTo(210f, 506f)
                lineTo(210f, 660f)
                lineTo(870f, 660f)
                lineTo(870f, 506f)
                lineTo(680f, 506f)
                quadTo(661f, 551f, 624.5f, 577.5f)
                quadTo(588f, 604f, 540f, 604f)
                quadTo(492f, 604f, 455.5f, 577.5f)
                quadTo(419f, 551f, 400f, 506f)
                lineTo(210f, 506f)
                close()
                moveTo(540f, 544f)
                quadTo(569f, 544f, 598f, 522f)
                quadTo(627f, 500f, 632f, 471f)
                quadTo(634f, 460f, 642f, 453f)
                quadTo(650f, 446f, 661f, 446f)
                lineTo(870f, 446f)
                lineTo(870f, 180f)
                lineTo(210f, 180f)
                lineTo(210f, 446f)
                lineTo(419f, 446f)
                quadTo(430f, 446f, 438f, 453f)
                quadTo(446f, 460f, 448f, 471f)
                quadTo(453f, 500f, 482f, 522f)
                quadTo(511f, 544f, 540f, 544f)
                close()
                moveTo(90f, 840f)
                quadTo(66f, 840f, 48f, 822f)
                quadTo(30f, 804f, 30f, 780f)
                lineTo(30f, 341f)
                quadTo(30f, 328.25f, 38.68f, 319.62f)
                quadTo(47.35f, 311f, 60.18f, 311f)
                quadTo(73f, 311f, 81.5f, 319.62f)
                quadTo(90f, 328.25f, 90f, 341f)
                lineTo(90f, 780f)
                lineTo(709f, 780f)
                quadTo(721.75f, 780f, 730.38f, 788.68f)
                quadTo(739f, 797.35f, 739f, 810.18f)
                quadTo(739f, 823f, 730.38f, 831.5f)
                quadTo(721.75f, 840f, 709f, 840f)
                lineTo(90f, 840f)
                close()
                moveTo(210f, 660f)
                lineTo(870f, 660f)
                lineTo(210f, 660f)
                close()
            }
        }.build()
        return _StackedInbox!!
    }

@Suppress("ObjectPropertyName")
private var _StackedInbox: ImageVector? = null
