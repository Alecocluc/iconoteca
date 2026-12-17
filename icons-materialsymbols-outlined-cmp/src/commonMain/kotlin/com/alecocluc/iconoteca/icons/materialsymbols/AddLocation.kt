package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddLocation: ImageVector
    get() {
        if (_AddLocation != null) {
            return _AddLocation!!
        }
        _AddLocation = ImageVector.Builder(
            name = "AddLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 550f)
                lineTo(510f, 550f)
                lineTo(510f, 430f)
                lineTo(630f, 430f)
                lineTo(630f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 250f)
                lineTo(450f, 250f)
                lineTo(450f, 370f)
                lineTo(330f, 370f)
                lineTo(330f, 430f)
                lineTo(450f, 430f)
                lineTo(450f, 550f)
                close()
                moveTo(480f, 801f)
                quadTo(613f, 680f, 676.5f, 581.5f)
                quadTo(740f, 483f, 740f, 408f)
                quadTo(740f, 290.21f, 664.5f, 215.1f)
                quadTo(589f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215.1f)
                quadTo(220f, 290.21f, 220f, 408f)
                quadTo(220f, 483f, 285f, 581.5f)
                quadTo(350f, 680f, 480f, 801f)
                close()
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
                moveTo(480f, 400f)
                close()
            }
        }.build()
        return _AddLocation!!
    }

@Suppress("ObjectPropertyName")
private var _AddLocation: ImageVector? = null
