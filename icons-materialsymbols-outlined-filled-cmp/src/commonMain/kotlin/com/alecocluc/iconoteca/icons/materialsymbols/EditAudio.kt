package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EditAudio: ImageVector
    get() {
        if (_EditAudio != null) {
            return _EditAudio!!
        }
        _EditAudio = ImageVector.Builder(
            name = "EditAudio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 880f)
                lineTo(80f, 731f)
                lineTo(230f, 581f)
                lineTo(273f, 623f)
                lineTo(195f, 701f)
                lineTo(766f, 701f)
                lineTo(688f, 623f)
                lineTo(730f, 581f)
                lineTo(880f, 731f)
                lineTo(730f, 880f)
                lineTo(687f, 838f)
                lineTo(765f, 761f)
                lineTo(196f, 761f)
                lineTo(272f, 838f)
                lineTo(230f, 880f)
                close()
                moveTo(450f, 513f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 513f)
                lineTo(450f, 513f)
                close()
                moveTo(285f, 434f)
                lineTo(285f, 120f)
                lineTo(345f, 120f)
                lineTo(345f, 434f)
                lineTo(285f, 434f)
                close()
                moveTo(615f, 434f)
                lineTo(615f, 120f)
                lineTo(675f, 120f)
                lineTo(675f, 434f)
                lineTo(615f, 434f)
                close()
                moveTo(120f, 327f)
                lineTo(120f, 226f)
                lineTo(180f, 226f)
                lineTo(180f, 327f)
                lineTo(120f, 327f)
                close()
                moveTo(780f, 327f)
                lineTo(780f, 226f)
                lineTo(840f, 226f)
                lineTo(840f, 327f)
                lineTo(780f, 327f)
                close()
            }
        }.build()
        return _EditAudio!!
    }

@Suppress("ObjectPropertyName")
private var _EditAudio: ImageVector? = null
