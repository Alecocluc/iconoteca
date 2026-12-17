package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StackHexagon: ImageVector
    get() {
        if (_StackHexagon != null) {
            return _StackHexagon!!
        }
        _StackHexagon = ImageVector.Builder(
            name = "StackHexagon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(584f, 555f)
                lineTo(705f, 486f)
                quadTo(711.75f, 482.29f, 715.88f, 475.23f)
                quadTo(720f, 468.17f, 720f, 460f)
                lineTo(720f, 322f)
                quadTo(720f, 313.83f, 715.88f, 306.77f)
                quadTo(711.75f, 299.71f, 705f, 296f)
                lineTo(584f, 227f)
                quadTo(577.32f, 223f, 569.16f, 223f)
                quadTo(561f, 223f, 554f, 227f)
                lineTo(433f, 296f)
                quadTo(426.25f, 299.71f, 422.13f, 306.77f)
                quadTo(418f, 313.83f, 418f, 322f)
                lineTo(418f, 460f)
                quadTo(418f, 468.17f, 422.13f, 475.23f)
                quadTo(426.25f, 482.29f, 433f, 486f)
                lineTo(554f, 555f)
                quadTo(560.68f, 559f, 568.84f, 559f)
                quadTo(577f, 559f, 584f, 555f)
                close()
                moveTo(318f, 702f)
                quadTo(294f, 702f, 276f, 684f)
                quadTo(258f, 666f, 258f, 642f)
                lineTo(258f, 140f)
                quadTo(258f, 116f, 276f, 98f)
                quadTo(294f, 80f, 318f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 642f)
                quadTo(880f, 666f, 862f, 684f)
                quadTo(844f, 702f, 820f, 702f)
                lineTo(318f, 702f)
                close()
                moveTo(318f, 642f)
                lineTo(820f, 642f)
                lineTo(820f, 140f)
                lineTo(318f, 140f)
                lineTo(318f, 642f)
                close()
                moveTo(569f, 391f)
                close()
                moveTo(206f, 820f)
                close()
                moveTo(213f, 879f)
                quadTo(188f, 882f, 168.5f, 867.5f)
                quadTo(149f, 853f, 146f, 828f)
                lineTo(82f, 330f)
                quadTo(79f, 305f, 94.5f, 285f)
                quadTo(110f, 265f, 135f, 262f)
                lineTo(167f, 259f)
                quadTo(181f, 257f, 190f, 266.14f)
                quadTo(199f, 275.29f, 199f, 289f)
                quadTo(199f, 301f, 191.42f, 308.92f)
                quadTo(183.83f, 316.84f, 173f, 319f)
                lineTo(142f, 322f)
                lineTo(207f, 820f)
                lineTo(776f, 751f)
                quadTo(788f, 749f, 798f, 757f)
                quadTo(808f, 765f, 810f, 777.39f)
                quadTo(812f, 789.78f, 804.5f, 798.89f)
                quadTo(797f, 808f, 784f, 810f)
                lineTo(213f, 879f)
                close()
                moveTo(569f, 495f)
                lineTo(478f, 442f)
                lineTo(478f, 340f)
                lineTo(569f, 287f)
                lineTo(660f, 340f)
                lineTo(660f, 442f)
                lineTo(569f, 495f)
                close()
            }
        }.build()
        return _StackHexagon!!
    }

@Suppress("ObjectPropertyName")
private var _StackHexagon: ImageVector? = null
