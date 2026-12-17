package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.RuleFolder: ImageVector
    get() {
        if (_RuleFolder != null) {
            return _RuleFolder!!
        }
        _RuleFolder = ImageVector.Builder(
            name = "RuleFolder",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(313f, 621f)
                lineTo(497f, 437f)
                lineTo(454f, 394f)
                lineTo(312f, 536f)
                lineTo(255f, 479f)
                lineTo(213f, 521f)
                lineTo(313f, 621f)
                close()
                moveTo(576f, 621f)
                lineTo(640f, 557f)
                lineTo(704f, 621f)
                lineTo(746f, 579f)
                lineTo(682f, 515f)
                lineTo(746f, 451f)
                lineTo(704f, 409f)
                lineTo(640f, 473f)
                lineTo(576f, 409f)
                lineTo(534f, 451f)
                lineTo(598f, 515f)
                lineTo(534f, 579f)
                lineTo(576f, 621f)
                close()
            }
        }.build()
        return _RuleFolder!!
    }

@Suppress("ObjectPropertyName")
private var _RuleFolder: ImageVector? = null
