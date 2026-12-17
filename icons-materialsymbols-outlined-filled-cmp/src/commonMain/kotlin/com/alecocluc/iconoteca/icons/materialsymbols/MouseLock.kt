package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MouseLock: ImageVector
    get() {
        if (_MouseLock != null) {
            return _MouseLock!!
        }
        _MouseLock = ImageVector.Builder(
            name = "MouseLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(635f, 880f)
                quadTo(620f, 880f, 606.5f, 866.5f)
                quadTo(593f, 853f, 593f, 838f)
                lineTo(593f, 716f)
                quadTo(593f, 701f, 606.5f, 687.5f)
                quadTo(620f, 674f, 635f, 674f)
                lineTo(635f, 634f)
                quadTo(635f, 598f, 658.5f, 573f)
                quadTo(682f, 548f, 717f, 548f)
                quadTo(752f, 548f, 775f, 573f)
                quadTo(798f, 598f, 798f, 634f)
                lineTo(798f, 674f)
                lineTo(799f, 674f)
                quadTo(813f, 674f, 826.5f, 687.5f)
                quadTo(840f, 701f, 840f, 716f)
                lineTo(840f, 838f)
                quadTo(840f, 853f, 826.5f, 866.5f)
                quadTo(813f, 880f, 799f, 880f)
                lineTo(635f, 880f)
                close()
                moveTo(675f, 674f)
                lineTo(759f, 674f)
                lineTo(759f, 634f)
                quadTo(759f, 614f, 747.5f, 601f)
                quadTo(736f, 588f, 717f, 588f)
                quadTo(697f, 588f, 686f, 601f)
                quadTo(675f, 614f, 675f, 634f)
                lineTo(675f, 674f)
                close()
                moveTo(200f, 340f)
                quadTo(200f, 232f, 271.5f, 152.5f)
                quadTo(343f, 73f, 450f, 62f)
                lineTo(450f, 340f)
                lineTo(200f, 340f)
                close()
                moveTo(510f, 340f)
                lineTo(510f, 62f)
                quadTo(617f, 73f, 688.5f, 152.5f)
                quadTo(760f, 232f, 760f, 340f)
                lineTo(510f, 340f)
                close()
                moveTo(480f, 880f)
                quadTo(363f, 880f, 281.5f, 798.5f)
                quadTo(200f, 717f, 200f, 600f)
                lineTo(200f, 400f)
                lineTo(760f, 400f)
                lineTo(760f, 507f)
                quadTo(749f, 505f, 738.5f, 503.5f)
                quadTo(728f, 502f, 717f, 502f)
                quadTo(644f, 502f, 592.5f, 553.5f)
                quadTo(541f, 605f, 541f, 678f)
                lineTo(541f, 873f)
                quadTo(526f, 876f, 511f, 878f)
                quadTo(496f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _MouseLock!!
    }

@Suppress("ObjectPropertyName")
private var _MouseLock: ImageVector? = null
