package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BusinessMessages: ImageVector
    get() {
        if (_BusinessMessages != null) {
            return _BusinessMessages!!
        }
        _BusinessMessages = ImageVector.Builder(
            name = "BusinessMessages",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 800f)
                quadTo(216f, 800f, 198f, 782f)
                quadTo(180f, 764f, 180f, 740f)
                lineTo(180f, 327f)
                lineTo(40f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(240f, 800f)
                close()
                moveTo(169f, 220f)
                lineTo(240f, 304f)
                lineTo(240f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(169f, 220f)
                close()
                moveTo(527f, 691f)
                lineTo(570f, 648f)
                lineTo(506f, 587f)
                lineTo(715f, 587f)
                lineTo(715f, 527f)
                lineTo(360f, 527f)
                lineTo(527f, 691f)
                close()
                moveTo(360f, 433f)
                lineTo(715f, 433f)
                lineTo(548f, 270f)
                lineTo(505f, 312f)
                lineTo(569f, 373f)
                lineTo(360f, 373f)
                lineTo(360f, 433f)
                close()
                moveTo(495f, 480f)
                close()
            }
        }.build()
        return _BusinessMessages!!
    }

@Suppress("ObjectPropertyName")
private var _BusinessMessages: ImageVector? = null
