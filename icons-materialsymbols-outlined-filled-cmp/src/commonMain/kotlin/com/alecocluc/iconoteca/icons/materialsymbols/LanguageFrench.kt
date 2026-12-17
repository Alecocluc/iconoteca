package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LanguageFrench: ImageVector
    get() {
        if (_LanguageFrench != null) {
            return _LanguageFrench!!
        }
        _LanguageFrench = ImageVector.Builder(
            name = "LanguageFrench",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 680f)
                lineTo(160f, 280f)
                lineTo(440f, 280f)
                lineTo(440f, 340f)
                lineTo(220f, 340f)
                lineTo(220f, 460f)
                lineTo(400f, 460f)
                lineTo(400f, 520f)
                lineTo(220f, 520f)
                lineTo(220f, 680f)
                lineTo(160f, 680f)
                close()
                moveTo(520f, 680f)
                lineTo(520f, 280f)
                lineTo(740f, 280f)
                quadTo(764.75f, 280f, 782.38f, 297.62f)
                quadTo(800f, 315.25f, 800f, 340f)
                lineTo(800f, 460f)
                quadTo(800f, 484.94f, 782.5f, 502.47f)
                quadTo(765f, 520f, 740f, 520f)
                lineTo(714f, 520f)
                lineTo(801f, 680f)
                lineTo(733f, 680f)
                lineTo(647f, 520f)
                lineTo(580f, 520f)
                lineTo(580f, 680f)
                lineTo(520f, 680f)
                close()
                moveTo(580f, 460f)
                lineTo(740f, 460f)
                lineTo(740f, 340f)
                lineTo(580f, 340f)
                lineTo(580f, 460f)
                close()
            }
        }.build()
        return _LanguageFrench!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageFrench: ImageVector? = null
