package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Checkroom: ImageVector
    get() {
        if (_Checkroom != null) {
            return _Checkroom!!
        }
        _Checkroom = ImageVector.Builder(
            name = "Checkroom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 800f)
                quadTo(97f, 800f, 88.5f, 791.5f)
                quadTo(80f, 783f, 80f, 770f)
                quadTo(80f, 763f, 83f, 757f)
                quadTo(86f, 751f, 92f, 746f)
                lineTo(450f, 465f)
                lineTo(450f, 410f)
                quadTo(450f, 398f, 458.5f, 389f)
                quadTo(467f, 380f, 479f, 380f)
                quadTo(513f, 380f, 536.5f, 356.5f)
                quadTo(560f, 333f, 560f, 299f)
                quadTo(560f, 266f, 536.5f, 243f)
                quadTo(513f, 220f, 480f, 220f)
                quadTo(447f, 220f, 423.5f, 243.5f)
                quadTo(400f, 267f, 400f, 300f)
                lineTo(340f, 300f)
                quadTo(340f, 242f, 381f, 201f)
                quadTo(422f, 160f, 480f, 160f)
                quadTo(538f, 160f, 579f, 200.5f)
                quadTo(620f, 241f, 620f, 299f)
                quadTo(620f, 348f, 589f, 385.5f)
                quadTo(558f, 423f, 510f, 437f)
                lineTo(510f, 465f)
                lineTo(868f, 746f)
                quadTo(874f, 751f, 877f, 757f)
                quadTo(880f, 763f, 880f, 770f)
                quadTo(880f, 783f, 871.5f, 791.5f)
                quadTo(863f, 800f, 850f, 800f)
                lineTo(110f, 800f)
                close()
                moveTo(200f, 740f)
                lineTo(760f, 740f)
                lineTo(480f, 517f)
                lineTo(200f, 740f)
                close()
            }
        }.build()
        return _Checkroom!!
    }

@Suppress("ObjectPropertyName")
private var _Checkroom: ImageVector? = null
