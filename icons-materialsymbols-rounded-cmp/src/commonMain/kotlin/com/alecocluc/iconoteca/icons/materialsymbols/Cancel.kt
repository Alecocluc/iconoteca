package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Cancel: ImageVector
    get() {
        if (_Cancel != null) {
            return _Cancel!!
        }
        _Cancel = ImageVector.Builder(
            name = "Cancel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 522f)
                lineTo(609f, 651f)
                quadTo(618f, 660f, 630f, 660f)
                quadTo(642f, 660f, 651f, 651f)
                quadTo(660f, 642f, 660f, 630f)
                quadTo(660f, 618f, 651f, 609f)
                lineTo(522f, 480f)
                lineTo(651f, 351f)
                quadTo(660f, 342f, 660f, 330f)
                quadTo(660f, 318f, 651f, 309f)
                quadTo(642f, 300f, 630f, 300f)
                quadTo(618f, 300f, 609f, 309f)
                lineTo(480f, 438f)
                lineTo(351f, 309f)
                quadTo(342f, 300f, 330f, 300f)
                quadTo(318f, 300f, 309f, 309f)
                quadTo(300f, 318f, 300f, 330f)
                quadTo(300f, 342f, 309f, 351f)
                lineTo(438f, 480f)
                lineTo(309f, 609f)
                quadTo(300f, 618f, 300f, 630f)
                quadTo(300f, 642f, 309f, 651f)
                quadTo(318f, 660f, 330f, 660f)
                quadTo(342f, 660f, 351f, 651f)
                lineTo(480f, 522f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Cancel!!
    }

@Suppress("ObjectPropertyName")
private var _Cancel: ImageVector? = null
