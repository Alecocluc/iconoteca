package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowDropDown: ImageVector
    get() {
        if (_ArrowDropDown != null) {
            return _ArrowDropDown!!
        }
        _ArrowDropDown = ImageVector.Builder(
            name = "ArrowDropDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 584f)
                lineTo(306f, 427f)
                quadTo(304f, 425f, 302.5f, 422.24f)
                quadTo(301f, 419.47f, 301f, 416.32f)
                quadTo(301f, 410f, 305.13f, 405.5f)
                quadTo(309.25f, 401f, 316f, 401f)
                lineTo(644f, 401f)
                quadTo(650.75f, 401f, 654.88f, 405.64f)
                quadTo(659f, 410.27f, 659f, 416.45f)
                quadTo(659f, 418f, 654f, 427f)
                lineTo(496f, 584f)
                quadTo(493f, 587f, 488.94f, 589f)
                quadTo(484.88f, 591f, 480f, 591f)
                quadTo(475.13f, 591f, 471.06f, 589f)
                quadTo(467f, 587f, 464f, 584f)
                close()
            }
        }.build()
        return _ArrowDropDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDropDown: ImageVector? = null
