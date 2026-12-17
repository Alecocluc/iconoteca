package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldWithHouse: ImageVector
    get() {
        if (_ShieldWithHouse != null) {
            return _ShieldWithHouse!!
        }
        _ShieldWithHouse = ImageVector.Builder(
            name = "ShieldWithHouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
                moveTo(480f, 368f)
                lineTo(236f, 558f)
                quadTo(258f, 630f, 303.5f, 688.5f)
                quadTo(349f, 747f, 410f, 784f)
                lineTo(410f, 610f)
                lineTo(550f, 610f)
                lineTo(550f, 784f)
                quadTo(611f, 747f, 656.5f, 688.5f)
                quadTo(702f, 630f, 724f, 558f)
                lineTo(480f, 368f)
                close()
                moveTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 450f, 221f, 465f)
                quadTo(222f, 480f, 224f, 493f)
                lineTo(480f, 293f)
                lineTo(736f, 493f)
                quadTo(738f, 480f, 739f, 465f)
                quadTo(740f, 450f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                close()
            }
        }.build()
        return _ShieldWithHouse!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWithHouse: ImageVector? = null
