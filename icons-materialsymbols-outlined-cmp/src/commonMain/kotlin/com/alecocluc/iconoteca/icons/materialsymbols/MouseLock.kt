package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MouseLock: ImageVector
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
                moveTo(480f, 400f)
                close()
                moveTo(480f, 880f)
                quadTo(362f, 880f, 281f, 799f)
                quadTo(200f, 718f, 200f, 600f)
                lineTo(200f, 340f)
                quadTo(200f, 222f, 281f, 141f)
                quadTo(362f, 60f, 480f, 60f)
                quadTo(598f, 60f, 679f, 141f)
                quadTo(760f, 222f, 760f, 340f)
                lineTo(760f, 507f)
                quadTo(745f, 503f, 730f, 502f)
                quadTo(715f, 501f, 700f, 503f)
                lineTo(700f, 400f)
                lineTo(260f, 400f)
                lineTo(260f, 600f)
                quadTo(260f, 691.3f, 324.35f, 755.65f)
                quadTo(388.7f, 820f, 480f, 820f)
                quadTo(496f, 820f, 511.5f, 818f)
                quadTo(527f, 816f, 541f, 811f)
                lineTo(541f, 874f)
                quadTo(526f, 877f, 511f, 878.5f)
                quadTo(496f, 880f, 480f, 880f)
                close()
                moveTo(260f, 340f)
                lineTo(450f, 340f)
                lineTo(450f, 122f)
                quadTo(366f, 133f, 313f, 196f)
                quadTo(260f, 259f, 260f, 340f)
                close()
                moveTo(510f, 340f)
                lineTo(700f, 340f)
                quadTo(700f, 259f, 647f, 196f)
                quadTo(594f, 133f, 510f, 122f)
                lineTo(510f, 340f)
                close()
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
                quadTo(759f, 614.45f, 747.5f, 601.23f)
                quadTo(736f, 588f, 716.5f, 588f)
                quadTo(697f, 588f, 686f, 601.23f)
                quadTo(675f, 614.45f, 675f, 634f)
                lineTo(675f, 674f)
                close()
                moveTo(480f, 400f)
                close()
                moveTo(510f, 340f)
                close()
                moveTo(450f, 340f)
                close()
            }
        }.build()
        return _MouseLock!!
    }

@Suppress("ObjectPropertyName")
private var _MouseLock: ImageVector? = null
