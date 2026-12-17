package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Merge: ImageVector
    get() {
        if (_Merge != null) {
            return _Merge!!
        }
        _Merge = ImageVector.Builder(
            name = "Merge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 616f)
                lineTo(277f, 819f)
                quadTo(268f, 828f, 256f, 828f)
                quadTo(244f, 828f, 235f, 819f)
                quadTo(226f, 810f, 226f, 798f)
                quadTo(226f, 786f, 235f, 777f)
                lineTo(410f, 602f)
                quadTo(434f, 578f, 442f, 558f)
                quadTo(450f, 538f, 450f, 499f)
                lineTo(450f, 234f)
                lineTo(381f, 303f)
                quadTo(372f, 312f, 360f, 312f)
                quadTo(348f, 312f, 339f, 303f)
                quadTo(330f, 294f, 330f, 282f)
                quadTo(330f, 270f, 339f, 261f)
                lineTo(459f, 141f)
                quadTo(468f, 132f, 480f, 132f)
                quadTo(492f, 132f, 501f, 141f)
                lineTo(621f, 261f)
                quadTo(630f, 270f, 630f, 282f)
                quadTo(630f, 294f, 621f, 303f)
                quadTo(612f, 312f, 600f, 312f)
                quadTo(588f, 312f, 579f, 303f)
                lineTo(510f, 234f)
                lineTo(510f, 499f)
                quadTo(510f, 538f, 518f, 558f)
                quadTo(526f, 578f, 550f, 602f)
                lineTo(725f, 777f)
                quadTo(734f, 786f, 734f, 798f)
                quadTo(734f, 810f, 725f, 819f)
                quadTo(716f, 828f, 704f, 828f)
                quadTo(692f, 828f, 683f, 819f)
                lineTo(480f, 616f)
                close()
            }
        }.build()
        return _Merge!!
    }

@Suppress("ObjectPropertyName")
private var _Merge: ImageVector? = null
