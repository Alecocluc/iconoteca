package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ShoppingBagSpeed: ImageVector
    get() {
        if (_ShoppingBagSpeed != null) {
            return _ShoppingBagSpeed!!
        }
        _ShoppingBagSpeed = ImageVector.Builder(
            name = "ShoppingBagSpeed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53f, 710f)
                lineTo(68f, 650f)
                lineTo(267f, 650f)
                lineTo(252f, 710f)
                lineTo(53f, 710f)
                close()
                moveTo(133f, 550f)
                lineTo(148f, 490f)
                lineTo(387f, 490f)
                lineTo(372f, 550f)
                lineTo(133f, 550f)
                close()
                moveTo(758f, 820f)
                lineTo(765f, 770f)
                lineTo(784f, 610f)
                lineTo(806f, 430f)
                lineTo(822f, 300f)
                lineTo(758f, 820f)
                close()
                moveTo(151f, 880f)
                lineTo(158f, 820f)
                lineTo(758f, 820f)
                lineTo(822f, 300f)
                lineTo(682f, 300f)
                lineTo(667f, 420f)
                lineTo(607f, 420f)
                lineTo(622f, 300f)
                lineTo(442f, 300f)
                lineTo(427f, 420f)
                lineTo(367f, 420f)
                lineTo(382f, 300f)
                lineTo(222f, 300f)
                lineTo(229f, 240f)
                lineTo(389f, 240f)
                lineTo(391f, 230f)
                quadTo(400f, 158f, 443.5f, 119f)
                quadTo(487f, 80f, 559f, 80f)
                quadTo(620f, 80f, 658.5f, 128.5f)
                quadTo(697f, 177f, 689f, 240f)
                lineTo(889f, 240f)
                lineTo(811f, 880f)
                lineTo(151f, 880f)
                close()
                moveTo(449f, 240f)
                lineTo(629f, 240f)
                quadTo(634f, 201f, 611.5f, 170.5f)
                quadTo(589f, 140f, 552f, 140f)
                quadTo(509f, 140f, 482.5f, 163.5f)
                quadTo(456f, 187f, 451f, 230f)
                lineTo(449f, 240f)
                close()
            }
        }.build()
        return _ShoppingBagSpeed!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagSpeed: ImageVector? = null
