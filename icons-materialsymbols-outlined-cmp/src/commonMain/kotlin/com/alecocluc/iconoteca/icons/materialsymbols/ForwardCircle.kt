package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ForwardCircle: ImageVector
    get() {
        if (_ForwardCircle != null) {
            return _ForwardCircle!!
        }
        _ForwardCircle = ImageVector.Builder(
            name = "ForwardCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 670f)
                quadTo(556f, 670f, 610.5f, 618f)
                quadTo(665f, 566f, 670f, 490f)
                lineTo(630f, 490f)
                quadTo(626f, 550f, 583f, 590f)
                quadTo(540f, 630f, 480f, 630f)
                quadTo(417f, 630f, 373.5f, 586.5f)
                quadTo(330f, 543f, 330f, 480f)
                quadTo(330f, 417f, 373.5f, 373.5f)
                quadTo(417f, 330f, 480f, 330f)
                lineTo(486f, 330f)
                lineTo(427f, 390f)
                lineTo(455f, 419f)
                lineTo(561f, 313f)
                lineTo(455f, 207f)
                lineTo(426f, 236f)
                lineTo(480f, 290f)
                quadTo(401f, 292f, 345.5f, 347f)
                quadTo(290f, 402f, 290f, 480f)
                quadTo(290f, 559f, 345.5f, 614.5f)
                quadTo(401f, 670f, 480f, 670f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ForwardCircle: ImageVector? = null
