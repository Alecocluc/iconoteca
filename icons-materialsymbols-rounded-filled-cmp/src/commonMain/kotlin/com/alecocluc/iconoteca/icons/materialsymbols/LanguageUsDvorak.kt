package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LanguageUsDvorak: ImageVector
    get() {
        if (_LanguageUsDvorak != null) {
            return _LanguageUsDvorak!!
        }
        _LanguageUsDvorak = ImageVector.Builder(
            name = "LanguageUsDvorak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 620f)
                lineTo(370f, 620f)
                lineTo(370f, 340f)
                lineTo(220f, 340f)
                lineTo(220f, 620f)
                close()
                moveTo(190f, 680f)
                quadTo(177.25f, 680f, 168.63f, 671.37f)
                quadTo(160f, 662.75f, 160f, 650f)
                lineTo(160f, 310f)
                quadTo(160f, 297.25f, 168.63f, 288.62f)
                quadTo(177.25f, 280f, 190f, 280f)
                lineTo(370f, 280f)
                quadTo(394.75f, 280f, 412.38f, 297.62f)
                quadTo(430f, 315.25f, 430f, 340f)
                lineTo(430f, 620f)
                quadTo(430f, 644.75f, 412.38f, 662.37f)
                quadTo(394.75f, 680f, 370f, 680f)
                lineTo(190f, 680f)
                close()
                moveTo(656.11f, 680f)
                quadTo(646f, 680f, 638.08f, 673.94f)
                quadTo(630.17f, 667.88f, 627f, 659f)
                lineTo(507f, 317f)
                quadTo(502f, 303f, 510.35f, 291.5f)
                quadTo(518.7f, 280f, 533.89f, 280f)
                quadTo(543f, 280f, 550.5f, 285.48f)
                quadTo(558f, 290.96f, 561f, 299f)
                lineTo(668f, 599f)
                lineTo(774f, 299f)
                quadTo(777f, 290.96f, 784.5f, 285.48f)
                quadTo(792f, 280f, 801f, 280f)
                quadTo(815f, 280f, 824f, 292f)
                quadTo(833f, 304f, 828f, 318f)
                lineTo(707f, 659f)
                quadTo(703.78f, 667.88f, 695.72f, 673.94f)
                quadTo(687.67f, 680f, 678f, 680f)
                lineTo(656.11f, 680f)
                close()
            }
        }.build()
        return _LanguageUsDvorak!!
    }

@Suppress("ObjectPropertyName")
private var _LanguageUsDvorak: ImageVector? = null
