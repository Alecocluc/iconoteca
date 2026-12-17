package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Money: ImageVector
    get() {
        if (_Money != null) {
            return _Money!!
        }
        _Money = ImageVector.Builder(
            name = "Money",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(602f, 641f)
                lineTo(733f, 641f)
                quadTo(745.75f, 641f, 754.38f, 632.37f)
                quadTo(763f, 623.75f, 763f, 611f)
                lineTo(763f, 349f)
                quadTo(763f, 336.25f, 754.38f, 327.62f)
                quadTo(745.75f, 319f, 733f, 319f)
                lineTo(602f, 319f)
                quadTo(589.25f, 319f, 580.63f, 327.62f)
                quadTo(572f, 336.25f, 572f, 349f)
                lineTo(572f, 611f)
                quadTo(572f, 623.75f, 580.63f, 632.37f)
                quadTo(589.25f, 641f, 602f, 641f)
                close()
                moveTo(632f, 581f)
                lineTo(632f, 379f)
                lineTo(703f, 379f)
                lineTo(703f, 581f)
                lineTo(632f, 581f)
                close()
                moveTo(354f, 641f)
                lineTo(480f, 641f)
                quadTo(492.75f, 641f, 501.38f, 632.37f)
                quadTo(510f, 623.75f, 510f, 611f)
                lineTo(510f, 349f)
                quadTo(510f, 336.25f, 501.38f, 327.62f)
                quadTo(492.75f, 319f, 480f, 319f)
                lineTo(354f, 319f)
                quadTo(341.25f, 319f, 332.63f, 327.62f)
                quadTo(324f, 336.25f, 324f, 349f)
                lineTo(324f, 611f)
                quadTo(324f, 623.75f, 332.63f, 632.37f)
                quadTo(341.25f, 641f, 354f, 641f)
                close()
                moveTo(384f, 581f)
                lineTo(384f, 379f)
                lineTo(450f, 379f)
                lineTo(450f, 581f)
                lineTo(384f, 581f)
                close()
                moveTo(197f, 641f)
                lineTo(257f, 641f)
                lineTo(257f, 319f)
                lineTo(197f, 319f)
                lineTo(197f, 641f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Money!!
    }

@Suppress("ObjectPropertyName")
private var _Money: ImageVector? = null
