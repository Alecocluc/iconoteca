package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VolumeOff: ImageVector
    get() {
        if (_VolumeOff != null) {
            return _VolumeOff!!
        }
        _VolumeOff = ImageVector.Builder(
            name = "VolumeOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 904f)
                lineTo(681f, 772f)
                quadTo(653f, 792f, 620.5f, 806.5f)
                quadTo(588f, 821f, 553f, 829f)
                lineTo(553f, 767f)
                quadTo(576f, 760f, 597.5f, 751.5f)
                quadTo(619f, 743f, 638f, 729f)
                lineTo(473f, 563f)
                lineTo(473f, 800f)
                lineTo(273f, 600f)
                lineTo(113f, 600f)
                lineTo(113f, 360f)
                lineTo(269f, 360f)
                lineTo(49f, 140f)
                lineTo(92f, 97f)
                lineTo(856f, 860f)
                lineTo(813f, 904f)
                close()
                moveTo(777f, 672f)
                lineTo(734f, 629f)
                quadTo(754f, 595f, 763.5f, 557.08f)
                quadTo(773f, 519.15f, 773f, 479f)
                quadTo(773f, 375.68f, 713f, 294.34f)
                quadTo(653f, 213f, 553f, 191f)
                lineTo(553f, 129f)
                quadTo(677f, 157f, 755f, 254.5f)
                quadTo(833f, 352f, 833f, 479f)
                quadTo(833f, 530f, 819f, 579f)
                quadTo(805f, 628f, 777f, 672f)
                close()
                moveTo(643f, 538f)
                lineTo(553f, 448f)
                lineTo(553f, 318f)
                quadTo(600f, 340f, 626.5f, 384f)
                quadTo(653f, 428f, 653f, 480f)
                quadTo(653f, 495f, 650.5f, 509.5f)
                quadTo(648f, 524f, 643f, 538f)
                close()
                moveTo(473f, 368f)
                lineTo(369f, 264f)
                lineTo(473f, 160f)
                lineTo(473f, 368f)
                close()
                moveTo(413f, 654f)
                lineTo(413f, 504f)
                lineTo(329f, 420f)
                lineTo(173f, 420f)
                lineTo(173f, 540f)
                lineTo(299f, 540f)
                lineTo(413f, 654f)
                close()
                moveTo(371f, 462f)
                close()
            }
        }.build()
        return _VolumeOff!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeOff: ImageVector? = null
