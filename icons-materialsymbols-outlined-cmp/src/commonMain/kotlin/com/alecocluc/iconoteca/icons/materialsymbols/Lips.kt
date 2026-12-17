package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Lips: ImageVector
    get() {
        if (_Lips != null) {
            return _Lips!!
        }
        _Lips = ImageVector.Builder(
            name = "Lips",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(473f, 713f)
                lineTo(489f, 713f)
                quadTo(615f, 713f, 697f, 645.5f)
                quadTo(779f, 578f, 844f, 472f)
                quadTo(779f, 495f, 682.5f, 519f)
                quadTo(586f, 543f, 481f, 543f)
                quadTo(376f, 543f, 279f, 518f)
                quadTo(182f, 493f, 117f, 471f)
                quadTo(182f, 579f, 264f, 646f)
                quadTo(346f, 713f, 473f, 713f)
                close()
                moveTo(473f, 760f)
                quadTo(324f, 760f, 205.5f, 667.5f)
                quadTo(87f, 575f, 39f, 433f)
                lineTo(261f, 221f)
                quadTo(274f, 209f, 290f, 203f)
                quadTo(306f, 197f, 323f, 197f)
                quadTo(336f, 197f, 349f, 200f)
                quadTo(362f, 203f, 373f, 211f)
                lineTo(481f, 282f)
                lineTo(589f, 212f)
                quadTo(600f, 205f, 612.5f, 201f)
                quadTo(625f, 197f, 638f, 197f)
                quadTo(655f, 197f, 670.5f, 203f)
                quadTo(686f, 209f, 698f, 220f)
                lineTo(919f, 417f)
                quadTo(874f, 571f, 756f, 665.5f)
                quadTo(638f, 760f, 489f, 760f)
                lineTo(473f, 760f)
                close()
                moveTo(482f, 496f)
                quadTo(587f, 496f, 684f, 469f)
                quadTo(781f, 442f, 837f, 421f)
                lineTo(660f, 252f)
                quadTo(655f, 248f, 650.5f, 246f)
                quadTo(646f, 244f, 640f, 244f)
                quadTo(636f, 244f, 632f, 245f)
                quadTo(628f, 246f, 624f, 248f)
                lineTo(482f, 336f)
                lineTo(339f, 248f)
                quadTo(335f, 246f, 331f, 245f)
                quadTo(327f, 244f, 323f, 244f)
                quadTo(317f, 244f, 312f, 246f)
                quadTo(307f, 248f, 302f, 252f)
                lineTo(126f, 421f)
                quadTo(182f, 443f, 279f, 469.5f)
                quadTo(376f, 496f, 482f, 496f)
                close()
            }
        }.build()
        return _Lips!!
    }

@Suppress("ObjectPropertyName")
private var _Lips: ImageVector? = null
