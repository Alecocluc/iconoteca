package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileArrowDown: ImageVector
    get() {
        if (_MobileArrowDown != null) {
            return _MobileArrowDown!!
        }
        _MobileArrowDown = ImageVector.Builder(
            name = "MobileArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 642f)
                lineTo(635f, 487f)
                lineTo(592f, 444f)
                lineTo(510f, 526f)
                lineTo(510f, 332f)
                lineTo(450f, 332f)
                lineTo(450f, 526f)
                lineTo(368f, 444f)
                lineTo(325f, 487f)
                lineTo(480f, 642f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowDown: ImageVector? = null
