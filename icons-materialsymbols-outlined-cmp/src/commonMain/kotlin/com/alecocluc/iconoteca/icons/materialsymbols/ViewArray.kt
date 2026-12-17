package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewArray: ImageVector
    get() {
        if (_ViewArray != null) {
            return _ViewArray!!
        }
        _ViewArray = ImageVector.Builder(
            name = "ViewArray",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 710f)
                lineTo(120f, 250f)
                quadTo(120f, 229.17f, 134.62f, 214.58f)
                quadTo(149.24f, 200f, 170.12f, 200f)
                quadTo(191f, 200f, 205.5f, 214.58f)
                quadTo(220f, 229.17f, 220f, 250f)
                lineTo(220f, 710f)
                quadTo(220f, 730.83f, 205.38f, 745.42f)
                quadTo(190.76f, 760f, 169.88f, 760f)
                quadTo(149f, 760f, 134.5f, 745.42f)
                quadTo(120f, 730.83f, 120f, 710f)
                close()
                moveTo(330f, 760f)
                quadTo(309.17f, 760f, 294.58f, 745.42f)
                quadTo(280f, 730.83f, 280f, 710f)
                lineTo(280f, 250f)
                quadTo(280f, 229.17f, 294.58f, 214.58f)
                quadTo(309.17f, 200f, 330f, 200f)
                lineTo(630f, 200f)
                quadTo(650.83f, 200f, 665.42f, 214.58f)
                quadTo(680f, 229.17f, 680f, 250f)
                lineTo(680f, 710f)
                quadTo(680f, 730.83f, 665.42f, 745.42f)
                quadTo(650.83f, 760f, 630f, 760f)
                lineTo(330f, 760f)
                close()
                moveTo(740f, 710f)
                lineTo(740f, 250f)
                quadTo(740f, 229.17f, 754.62f, 214.58f)
                quadTo(769.24f, 200f, 790.12f, 200f)
                quadTo(811f, 200f, 825.5f, 214.58f)
                quadTo(840f, 229.17f, 840f, 250f)
                lineTo(840f, 710f)
                quadTo(840f, 730.83f, 825.38f, 745.42f)
                quadTo(810.76f, 760f, 789.88f, 760f)
                quadTo(769f, 760f, 754.5f, 745.42f)
                quadTo(740f, 730.83f, 740f, 710f)
                close()
                moveTo(340f, 700f)
                lineTo(620f, 700f)
                lineTo(620f, 260f)
                lineTo(340f, 260f)
                lineTo(340f, 700f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ViewArray!!
    }

@Suppress("ObjectPropertyName")
private var _ViewArray: ImageVector? = null
