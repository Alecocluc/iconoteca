package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalFireDepartment: ImageVector
    get() {
        if (_LocalFireDepartment != null) {
            return _LocalFireDepartment!!
        }
        _LocalFireDepartment = ImageVector.Builder(
            name = "LocalFireDepartment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 560f)
                quadTo(160f, 444f, 231.5f, 335f)
                quadTo(303f, 226f, 428f, 149f)
                quadTo(445f, 138f, 462.5f, 148.5f)
                quadTo(480f, 159f, 480f, 180f)
                lineTo(480f, 252f)
                quadTo(480f, 286f, 503.5f, 309f)
                quadTo(527f, 332f, 561f, 332f)
                quadTo(579f, 332f, 594.5f, 324.5f)
                quadTo(610f, 317f, 622f, 302f)
                quadTo(630f, 293f, 640f, 289.5f)
                quadTo(650f, 286f, 659f, 292f)
                quadTo(725f, 337f, 762.5f, 408f)
                quadTo(800f, 479f, 800f, 560f)
                quadTo(800f, 655f, 751f, 731.5f)
                quadTo(702f, 808f, 622f, 847f)
                quadTo(645f, 821f, 657.5f, 789f)
                quadTo(670f, 757f, 670f, 722f)
                quadTo(670f, 684f, 656f, 650.5f)
                quadTo(642f, 617f, 615f, 590f)
                lineTo(480f, 458f)
                lineTo(346f, 590f)
                quadTo(318f, 617f, 304f, 650.5f)
                quadTo(290f, 684f, 290f, 722f)
                quadTo(290f, 757f, 302.5f, 789f)
                quadTo(315f, 821f, 338f, 847f)
                quadTo(258f, 808f, 209f, 731.5f)
                quadTo(160f, 655f, 160f, 560f)
                close()
                moveTo(480f, 542f)
                lineTo(572f, 632f)
                quadTo(590f, 650f, 600f, 673f)
                quadTo(610f, 696f, 610f, 722f)
                quadTo(610f, 775f, 572f, 812.5f)
                quadTo(534f, 850f, 480f, 850f)
                quadTo(426f, 850f, 388f, 812.5f)
                quadTo(350f, 775f, 350f, 722f)
                quadTo(350f, 696f, 359.5f, 673f)
                quadTo(369f, 650f, 388f, 632f)
                lineTo(480f, 542f)
                close()
            }
        }.build()
        return _LocalFireDepartment!!
    }

@Suppress("ObjectPropertyName")
private var _LocalFireDepartment: ImageVector? = null
