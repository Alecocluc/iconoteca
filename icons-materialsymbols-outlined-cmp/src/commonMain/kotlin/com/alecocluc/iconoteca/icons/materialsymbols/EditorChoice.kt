package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EditorChoice: ImageVector
    get() {
        if (_EditorChoice != null) {
            return _EditorChoice!!
        }
        _EditorChoice = ImageVector.Builder(
            name = "EditorChoice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 920f)
                lineTo(250f, 577f)
                lineTo(122f, 370f)
                lineTo(301f, 80f)
                lineTo(659f, 80f)
                lineTo(838f, 370f)
                lineTo(710f, 577f)
                lineTo(710f, 920f)
                lineTo(480f, 843f)
                lineTo(250f, 920f)
                close()
                moveTo(310f, 836f)
                lineTo(480f, 781f)
                lineTo(650f, 836f)
                lineTo(650f, 660f)
                lineTo(310f, 660f)
                lineTo(310f, 836f)
                close()
                moveTo(334f, 140f)
                lineTo(192f, 370f)
                lineTo(334f, 600f)
                lineTo(626f, 600f)
                lineTo(768f, 370f)
                lineTo(626f, 140f)
                lineTo(334f, 140f)
                close()
                moveTo(438f, 519f)
                lineTo(310f, 392f)
                lineTo(353f, 349f)
                lineTo(438f, 434f)
                lineTo(607f, 264f)
                lineTo(650f, 306f)
                lineTo(438f, 519f)
                close()
                moveTo(310f, 660f)
                lineTo(650f, 660f)
                lineTo(310f, 660f)
                close()
            }
        }.build()
        return _EditorChoice!!
    }

@Suppress("ObjectPropertyName")
private var _EditorChoice: ImageVector? = null
