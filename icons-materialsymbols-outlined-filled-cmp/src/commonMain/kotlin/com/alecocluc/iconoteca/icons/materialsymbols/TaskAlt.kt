package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TaskAlt: ImageVector
    get() {
        if (_TaskAlt != null) {
            return _TaskAlt!!
        }
        _TaskAlt = ImageVector.Builder(
            name = "TaskAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(543f, 80f, 599.5f, 98f)
                quadTo(656f, 116f, 704f, 148f)
                lineTo(643f, 209f)
                quadTo(607f, 188f, 566f, 176f)
                quadTo(525f, 164f, 480f, 164f)
                quadTo(349f, 164f, 256.5f, 256.5f)
                quadTo(164f, 349f, 164f, 480f)
                quadTo(164f, 611f, 256.5f, 703.5f)
                quadTo(349f, 796f, 480f, 796f)
                quadTo(611f, 796f, 703.5f, 703.5f)
                quadTo(796f, 611f, 796f, 480f)
                quadTo(796f, 463f, 794.5f, 447.5f)
                quadTo(793f, 432f, 790f, 417f)
                lineTo(858f, 349f)
                quadTo(869f, 380f, 874.5f, 412.5f)
                quadTo(880f, 445f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(425f, 663f)
                lineTo(254f, 491f)
                lineTo(313f, 432f)
                lineTo(426f, 545f)
                lineTo(821f, 150f)
                lineTo(880f, 208f)
                lineTo(425f, 663f)
                close()
            }
        }.build()
        return _TaskAlt!!
    }

@Suppress("ObjectPropertyName")
private var _TaskAlt: ImageVector? = null
