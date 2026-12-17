package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Mail: ImageVector
    get() {
        if (_Mail != null) {
            return _Mail!!
        }
        _Mail = ImageVector.Builder(
            name = "Mail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(488.5f, 490.5f)
                quadTo(492f, 489f, 496f, 487f)
                lineTo(810f, 282f)
                quadTo(815f, 279f, 817.5f, 274f)
                quadTo(820f, 269f, 820f, 263f)
                quadTo(820f, 250f, 808.5f, 242.5f)
                quadTo(797f, 235f, 785f, 243f)
                lineTo(480f, 438f)
                lineTo(176f, 243f)
                quadTo(164f, 235f, 152f, 242f)
                quadTo(140f, 249f, 140f, 262f)
                quadTo(140f, 268f, 143f, 273.5f)
                quadTo(146f, 279f, 150f, 282f)
                lineTo(464f, 487f)
                quadTo(468f, 489f, 471.5f, 490.5f)
                quadTo(475f, 492f, 480f, 492f)
                quadTo(485f, 492f, 488.5f, 490.5f)
                close()
            }
        }.build()
        return _Mail!!
    }

@Suppress("ObjectPropertyName")
private var _Mail: ImageVector? = null
