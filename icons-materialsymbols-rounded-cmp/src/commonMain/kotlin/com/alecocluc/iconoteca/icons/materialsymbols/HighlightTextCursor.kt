package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HighlightTextCursor: ImageVector
    get() {
        if (_HighlightTextCursor != null) {
            return _HighlightTextCursor!!
        }
        _HighlightTextCursor = ImageVector.Builder(
            name = "HighlightTextCursor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(480.5f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 479.5f)
                quadTo(820f, 338f, 721.19f, 239f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480.5f, 820f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(393f, 680f)
                lineTo(573f, 680f)
                quadTo(585.75f, 680f, 594.38f, 671.32f)
                quadTo(603f, 662.65f, 603f, 649.82f)
                quadTo(603f, 637f, 594.38f, 628.5f)
                quadTo(585.75f, 620f, 573f, 620f)
                lineTo(513f, 620f)
                lineTo(513f, 334f)
                lineTo(573f, 334f)
                quadTo(585.75f, 334f, 594.38f, 325.32f)
                quadTo(603f, 316.65f, 603f, 303.82f)
                quadTo(603f, 291f, 594.38f, 282.5f)
                quadTo(585.75f, 274f, 573f, 274f)
                lineTo(393f, 274f)
                quadTo(380.25f, 274f, 371.63f, 282.68f)
                quadTo(363f, 291.35f, 363f, 304.18f)
                quadTo(363f, 317f, 371.63f, 325.5f)
                quadTo(380.25f, 334f, 393f, 334f)
                lineTo(453f, 334f)
                lineTo(453f, 620f)
                lineTo(393f, 620f)
                quadTo(380.25f, 620f, 371.63f, 628.68f)
                quadTo(363f, 637.35f, 363f, 650.18f)
                quadTo(363f, 663f, 371.63f, 671.5f)
                quadTo(380.25f, 680f, 393f, 680f)
                close()
            }
        }.build()
        return _HighlightTextCursor!!
    }

@Suppress("ObjectPropertyName")
private var _HighlightTextCursor: ImageVector? = null
