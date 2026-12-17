package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewWeek: ImageVector
    get() {
        if (_ViewWeek != null) {
            return _ViewWeek!!
        }
        _ViewWeek = ImageVector.Builder(
            name = "ViewWeek",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141f, 800f)
                quadTo(115f, 800f, 98f, 783f)
                quadTo(81f, 766f, 81f, 740f)
                lineTo(81f, 220f)
                quadTo(81f, 194f, 98f, 177f)
                quadTo(115f, 160f, 141f, 160f)
                lineTo(251f, 160f)
                quadTo(277f, 160f, 294f, 177f)
                quadTo(311f, 194f, 311f, 220f)
                lineTo(311f, 740f)
                quadTo(311f, 766f, 294f, 783f)
                quadTo(277f, 800f, 251f, 800f)
                lineTo(141f, 800f)
                close()
                moveTo(431f, 800f)
                quadTo(405f, 800f, 388f, 783f)
                quadTo(371f, 766f, 371f, 740f)
                lineTo(371f, 220f)
                quadTo(371f, 194f, 388f, 177f)
                quadTo(405f, 160f, 431f, 160f)
                lineTo(530f, 160f)
                quadTo(556f, 160f, 573f, 177f)
                quadTo(590f, 194f, 590f, 220f)
                lineTo(590f, 740f)
                quadTo(590f, 766f, 573f, 783f)
                quadTo(556f, 800f, 530f, 800f)
                lineTo(431f, 800f)
                close()
                moveTo(710f, 800f)
                quadTo(684f, 800f, 667f, 783f)
                quadTo(650f, 766f, 650f, 740f)
                lineTo(650f, 220f)
                quadTo(650f, 194f, 667f, 177f)
                quadTo(684f, 160f, 710f, 160f)
                lineTo(820f, 160f)
                quadTo(846f, 160f, 863f, 177f)
                quadTo(880f, 194f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 766f, 863f, 783f)
                quadTo(846f, 800f, 820f, 800f)
                lineTo(710f, 800f)
                close()
            }
        }.build()
        return _ViewWeek!!
    }

@Suppress("ObjectPropertyName")
private var _ViewWeek: ImageVector? = null
