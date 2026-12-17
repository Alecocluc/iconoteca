package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShiftLock: ImageVector
    get() {
        if (_ShiftLock != null) {
            return _ShiftLock!!
        }
        _ShiftLock = ImageVector.Builder(
            name = "ShiftLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 710f)
                lineTo(320f, 530f)
                lineTo(182f, 530f)
                quadTo(162.64f, 530f, 154.82f, 513f)
                quadTo(147f, 496f, 159f, 481f)
                lineTo(457f, 109f)
                quadTo(465.88f, 98f, 479.94f, 98f)
                quadTo(494f, 98f, 503f, 109f)
                lineTo(801f, 481f)
                quadTo(813f, 496f, 805.18f, 513f)
                quadTo(797.36f, 530f, 778f, 530f)
                lineTo(640f, 530f)
                lineTo(640f, 710f)
                quadTo(640f, 722.75f, 631.38f, 731.37f)
                quadTo(622.75f, 740f, 610f, 740f)
                lineTo(350f, 740f)
                quadTo(337.25f, 740f, 328.63f, 731.37f)
                quadTo(320f, 722.75f, 320f, 710f)
                close()
                moveTo(380f, 680f)
                lineTo(580f, 680f)
                lineTo(580f, 470f)
                lineTo(713f, 470f)
                lineTo(480f, 174f)
                lineTo(247f, 470f)
                lineTo(380f, 470f)
                lineTo(380f, 680f)
                close()
                moveTo(480f, 427f)
                close()
                moveTo(170f, 880f)
                quadTo(157.25f, 880f, 148.63f, 871.32f)
                quadTo(140f, 862.65f, 140f, 849.82f)
                quadTo(140f, 837f, 148.63f, 828.5f)
                quadTo(157.25f, 820f, 170f, 820f)
                lineTo(790f, 820f)
                quadTo(802.75f, 820f, 811.38f, 828.68f)
                quadTo(820f, 837.35f, 820f, 850.18f)
                quadTo(820f, 863f, 811.38f, 871.5f)
                quadTo(802.75f, 880f, 790f, 880f)
                lineTo(170f, 880f)
                close()
            }
        }.build()
        return _ShiftLock!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftLock: ImageVector? = null
