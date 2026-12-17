package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FamilyHome: ImageVector
    get() {
        if (_FamilyHome != null) {
            return _FamilyHome!!
        }
        _FamilyHome = ImageVector.Builder(
            name = "FamilyHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 119f)
                lineTo(920f, 447f)
                lineTo(886f, 494f)
                lineTo(800f, 429f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 429f)
                lineTo(74f, 494f)
                lineTo(40f, 447f)
                lineTo(480f, 119f)
                close()
                moveTo(310f, 482f)
                quadTo(310f, 530f, 362f, 591f)
                quadTo(414f, 652f, 480f, 711f)
                quadTo(546f, 652f, 598f, 591f)
                quadTo(650f, 530f, 650f, 482f)
                quadTo(650f, 443f, 624.5f, 417.5f)
                quadTo(599f, 392f, 560f, 392f)
                quadTo(537f, 392f, 516f, 403.5f)
                quadTo(495f, 415f, 480f, 431f)
                quadTo(465f, 415f, 444f, 403.5f)
                quadTo(423f, 392f, 400f, 392f)
                quadTo(361f, 392f, 335.5f, 417.5f)
                quadTo(310f, 443f, 310f, 482f)
                close()
                moveTo(740f, 780f)
                lineTo(740f, 388f)
                lineTo(480f, 194f)
                lineTo(220f, 388f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                close()
                moveTo(740f, 780f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                close()
            }
        }.build()
        return _FamilyHome!!
    }

@Suppress("ObjectPropertyName")
private var _FamilyHome: ImageVector? = null
