package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowShapeUpStack: ImageVector
    get() {
        if (_ArrowShapeUpStack != null) {
            return _ArrowShapeUpStack!!
        }
        _ArrowShapeUpStack = ImageVector.Builder(
            name = "ArrowShapeUpStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(363f, 770f)
                lineTo(363f, 676f)
                lineTo(213f, 676f)
                quadTo(198f, 676f, 192f, 662.5f)
                quadTo(186f, 649f, 196f, 638f)
                lineTo(459f, 357f)
                quadTo(468f, 347f, 481f, 347f)
                quadTo(494f, 347f, 503f, 357f)
                lineTo(766f, 638f)
                quadTo(776f, 649f, 770f, 662.5f)
                quadTo(764f, 676f, 749f, 676f)
                lineTo(598f, 676f)
                lineTo(598f, 770f)
                quadTo(598f, 783f, 589.5f, 791.5f)
                quadTo(581f, 800f, 568f, 800f)
                lineTo(393f, 800f)
                quadTo(380f, 800f, 371.5f, 791.5f)
                quadTo(363f, 783f, 363f, 770f)
                close()
                moveTo(481f, 216f)
                lineTo(253f, 460f)
                quadTo(248f, 465f, 243f, 467.5f)
                quadTo(238f, 470f, 231f, 470f)
                quadTo(211f, 470f, 202.5f, 451.5f)
                quadTo(194f, 433f, 208f, 418f)
                lineTo(459f, 150f)
                quadTo(468f, 140f, 481f, 140f)
                quadTo(494f, 140f, 503f, 150f)
                lineTo(754f, 419f)
                quadTo(768f, 434f, 759.5f, 452f)
                quadTo(751f, 470f, 731f, 470f)
                quadTo(724f, 470f, 719f, 467.5f)
                quadTo(714f, 465f, 709f, 460f)
                lineTo(481f, 216f)
                close()
            }
        }.build()
        return _ArrowShapeUpStack!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShapeUpStack: ImageVector? = null
