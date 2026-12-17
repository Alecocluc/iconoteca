package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PulseAlert: ImageVector
    get() {
        if (_PulseAlert != null) {
            return _PulseAlert!!
        }
        _PulseAlert = ImageVector.Builder(
            name = "PulseAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(131f, 490f)
                quadTo(107f, 455f, 94.5f, 414.5f)
                quadTo(82f, 374f, 82f, 334f)
                quadTo(82f, 250f, 134f, 185f)
                quadTo(186f, 120f, 290f, 120f)
                quadTo(347f, 120f, 396f, 146.5f)
                quadTo(445f, 173f, 480f, 224f)
                quadTo(516f, 173f, 564.5f, 146.5f)
                quadTo(613f, 120f, 670f, 120f)
                quadTo(773f, 120f, 826f, 189.5f)
                quadTo(879f, 259f, 879f, 354f)
                quadTo(848f, 324f, 807.5f, 307f)
                quadTo(767f, 290f, 720f, 290f)
                quadTo(632f, 290f, 567.5f, 347.5f)
                quadTo(503f, 405f, 492f, 490f)
                lineTo(416f, 490f)
                lineTo(345f, 384f)
                quadTo(340f, 377f, 333.5f, 373.5f)
                quadTo(327f, 370f, 320f, 370f)
                quadTo(313f, 370f, 307f, 373.5f)
                quadTo(301f, 377f, 296f, 384f)
                lineTo(224f, 490f)
                lineTo(131f, 490f)
                close()
                moveTo(480f, 839f)
                lineTo(381f, 748f)
                quadTo(305f, 678f, 257.5f, 631.5f)
                quadTo(210f, 585f, 179f, 550f)
                lineTo(240f, 550f)
                quadTo(248f, 550f, 254f, 546.5f)
                quadTo(260f, 543f, 265f, 537f)
                lineTo(320f, 454f)
                lineTo(375f, 537f)
                quadTo(380f, 543f, 386f, 546.5f)
                quadTo(392f, 550f, 400f, 550f)
                lineTo(492f, 550f)
                quadTo(500f, 606f, 530.5f, 650.5f)
                quadTo(561f, 695f, 608f, 721f)
                quadTo(601f, 728f, 594f, 734.5f)
                quadTo(587f, 741f, 579f, 748f)
                lineTo(480f, 839f)
                close()
                moveTo(698.5f, 661.5f)
                quadTo(690f, 653f, 690f, 640f)
                quadTo(690f, 627f, 698.5f, 618.5f)
                quadTo(707f, 610f, 720f, 610f)
                quadTo(733f, 610f, 741.5f, 618.5f)
                quadTo(750f, 627f, 750f, 640f)
                quadTo(750f, 653f, 741.5f, 661.5f)
                quadTo(733f, 670f, 720f, 670f)
                quadTo(707f, 670f, 698.5f, 661.5f)
                close()
                moveTo(690f, 550f)
                lineTo(690f, 370f)
                lineTo(750f, 370f)
                lineTo(750f, 550f)
                lineTo(690f, 550f)
                close()
            }
        }.build()
        return _PulseAlert!!
    }

@Suppress("ObjectPropertyName")
private var _PulseAlert: ImageVector? = null
