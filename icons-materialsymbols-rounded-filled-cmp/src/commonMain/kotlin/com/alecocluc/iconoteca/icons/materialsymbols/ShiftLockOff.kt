package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShiftLockOff: ImageVector
    get() {
        if (_ShiftLockOff != null) {
            return _ShiftLockOff!!
        }
        _ShiftLockOff = ImageVector.Builder(
            name = "ShiftLockOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 849.82f)
                quadTo(140f, 837f, 148.63f, 828.5f)
                quadTo(157.25f, 820f, 170f, 820f)
                lineTo(790f, 820f)
                quadTo(802.75f, 820f, 811.38f, 828.68f)
                quadTo(820f, 837.35f, 820f, 850.18f)
                quadTo(820f, 863f, 811.38f, 871.5f)
                quadTo(802.75f, 880f, 790f, 880f)
                lineTo(170f, 880f)
                quadTo(157.25f, 880f, 148.63f, 871.32f)
                quadTo(140f, 862.65f, 140f, 849.82f)
                close()
                moveTo(182f, 530f)
                quadTo(162.64f, 530f, 154.82f, 513f)
                quadTo(147f, 496f, 159f, 481f)
                lineTo(302f, 302f)
                lineTo(640f, 640f)
                lineTo(640f, 710f)
                quadTo(640f, 722.75f, 631.38f, 731.37f)
                quadTo(622.75f, 740f, 610f, 740f)
                lineTo(350f, 740f)
                quadTo(337.25f, 740f, 328.63f, 731.37f)
                quadTo(320f, 722.75f, 320f, 710f)
                lineTo(320f, 530f)
                lineTo(182f, 530f)
                close()
                moveTo(503f, 109f)
                lineTo(801f, 481f)
                quadTo(813f, 496f, 805.18f, 513f)
                quadTo(797.36f, 530f, 778f, 530f)
                lineTo(641f, 530f)
                quadTo(628.56f, 530f, 617.28f, 525f)
                quadTo(606f, 520f, 598f, 512f)
                lineTo(359f, 274f)
                quadTo(350.54f, 265.88f, 349.77f, 254.44f)
                quadTo(349f, 243f, 357f, 234f)
                lineTo(457f, 109f)
                quadTo(465.88f, 98f, 479.94f, 98f)
                quadTo(494f, 98f, 503f, 109f)
                close()
                moveTo(812f, 897f)
                lineTo(47f, 133f)
                quadTo(38f, 123.93f, 38f, 111.47f)
                quadTo(38f, 99f, 47.05f, 90f)
                quadTo(56.11f, 81f, 68.55f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 854.95f, 897f)
                quadTo(845.89f, 906f, 833.45f, 906f)
                quadTo(821f, 906f, 812f, 897f)
                close()
            }
        }.build()
        return _ShiftLockOff!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftLockOff: ImageVector? = null
