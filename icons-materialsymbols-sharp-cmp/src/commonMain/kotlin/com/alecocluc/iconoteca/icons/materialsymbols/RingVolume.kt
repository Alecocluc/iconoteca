package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.RingVolume: ImageVector
    get() {
        if (_RingVolume != null) {
            return _RingVolume!!
        }
        _RingVolume = ImageVector.Builder(
            name = "RingVolume",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 268f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 268f)
                lineTo(450f, 268f)
                close()
                moveTo(710f, 380f)
                lineTo(667f, 336f)
                lineTo(800f, 205f)
                lineTo(839f, 249f)
                lineTo(710f, 380f)
                close()
                moveTo(254f, 380f)
                lineTo(120f, 249f)
                lineTo(163f, 205f)
                lineTo(293f, 336f)
                lineTo(254f, 380f)
                close()
                moveTo(158f, 836f)
                lineTo(22f, 700f)
                lineTo(53f, 665f)
                quadTo(135f, 575f, 246.5f, 527.5f)
                quadTo(358f, 480f, 480f, 480f)
                quadTo(601f, 480f, 713f, 527.5f)
                quadTo(825f, 575f, 907f, 665f)
                lineTo(938f, 700f)
                lineTo(802f, 836f)
                lineTo(651f, 723f)
                lineTo(651f, 569f)
                quadTo(609f, 553f, 565.5f, 546.5f)
                quadTo(522f, 540f, 480f, 540f)
                quadTo(438f, 540f, 394.5f, 546.5f)
                quadTo(351f, 553f, 309f, 569f)
                lineTo(309f, 723f)
                lineTo(158f, 836f)
                close()
                moveTo(244f, 594f)
                quadTo(205f, 613f, 170.5f, 639.5f)
                quadTo(136f, 666f, 104f, 696f)
                lineTo(161f, 755f)
                lineTo(244f, 694f)
                lineTo(244f, 594f)
                close()
                moveTo(711f, 590f)
                lineTo(711f, 688f)
                lineTo(798f, 754f)
                lineTo(856f, 696f)
                quadTo(824f, 663f, 787.5f, 637.5f)
                quadTo(751f, 612f, 711f, 590f)
                close()
                moveTo(244f, 594f)
                close()
                moveTo(711f, 590f)
                close()
            }
        }.build()
        return _RingVolume!!
    }

@Suppress("ObjectPropertyName")
private var _RingVolume: ImageVector? = null
