package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PinchZoomOut: ImageVector
    get() {
        if (_PinchZoomOut != null) {
            return _PinchZoomOut!!
        }
        _PinchZoomOut = ImageVector.Builder(
            name = "PinchZoomOut",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 470f)
                lineTo(40f, 300f)
                lineTo(80f, 300f)
                lineTo(80f, 402f)
                lineTo(211f, 271f)
                lineTo(239f, 299f)
                lineTo(108f, 430f)
                lineTo(210f, 430f)
                lineTo(210f, 470f)
                lineTo(40f, 470f)
                close()
                moveTo(299f, 239f)
                lineTo(271f, 211f)
                lineTo(402f, 80f)
                lineTo(300f, 80f)
                lineTo(300f, 40f)
                lineTo(470f, 40f)
                lineTo(470f, 210f)
                lineTo(430f, 210f)
                lineTo(430f, 108f)
                lineTo(299f, 239f)
                close()
                moveTo(590f, 920f)
                quadTo(568.12f, 920f, 548.06f, 912f)
                quadTo(528f, 904f, 512f, 888f)
                lineTo(304f, 680f)
                lineTo(319f, 658f)
                quadTo(330f, 642f, 347.5f, 635.5f)
                quadTo(365f, 629f, 384f, 634f)
                lineTo(480f, 660f)
                lineTo(480f, 320f)
                quadTo(480f, 307.25f, 488.68f, 298.62f)
                quadTo(497.35f, 290f, 510.18f, 290f)
                quadTo(523f, 290f, 531.5f, 298.62f)
                quadTo(540f, 307.25f, 540f, 320f)
                lineTo(540f, 740f)
                lineTo(416f, 707f)
                lineTo(555.18f, 846.18f)
                quadTo(562f, 853f, 571.13f, 856.5f)
                quadTo(580.26f, 860f, 590f, 860f)
                lineTo(760f, 860f)
                quadTo(802f, 860f, 831f, 831f)
                quadTo(860f, 802f, 860f, 760f)
                lineTo(860f, 580f)
                quadTo(860f, 567.25f, 868.68f, 558.62f)
                quadTo(877.35f, 550f, 890.18f, 550f)
                quadTo(903f, 550f, 911.5f, 558.62f)
                quadTo(920f, 567.25f, 920f, 580f)
                lineTo(920f, 760f)
                quadTo(920f, 826f, 873f, 873f)
                quadTo(826f, 920f, 760f, 920f)
                lineTo(590f, 920f)
                close()
                moveTo(607f, 630f)
                lineTo(607f, 460f)
                quadTo(607f, 447.25f, 615.68f, 438.62f)
                quadTo(624.35f, 430f, 637.18f, 430f)
                quadTo(650f, 430f, 658.5f, 438.62f)
                quadTo(667f, 447.25f, 667f, 460f)
                lineTo(667f, 630f)
                lineTo(607f, 630f)
                close()
                moveTo(733f, 630f)
                lineTo(733f, 500f)
                quadTo(733f, 487.25f, 741.68f, 478.62f)
                quadTo(750.35f, 470f, 763.18f, 470f)
                quadTo(776f, 470f, 784.5f, 478.62f)
                quadTo(793f, 487.25f, 793f, 500f)
                lineTo(793f, 630f)
                lineTo(733f, 630f)
                close()
                moveTo(687f, 735f)
                close()
            }
        }.build()
        return _PinchZoomOut!!
    }

@Suppress("ObjectPropertyName")
private var _PinchZoomOut: ImageVector? = null
