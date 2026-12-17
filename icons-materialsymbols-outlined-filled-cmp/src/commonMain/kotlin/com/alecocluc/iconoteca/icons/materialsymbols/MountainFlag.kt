package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MountainFlag: ImageVector
    get() {
        if (_MountainFlag != null) {
            return _MountainFlag!!
        }
        _MountainFlag = ImageVector.Builder(
            name = "MountainFlag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(276f, 482f)
                lineTo(320f, 394f)
                quadTo(328f, 378f, 342f, 369f)
                quadTo(356f, 360f, 373f, 360f)
                lineTo(450f, 360f)
                lineTo(450f, 80f)
                lineTo(704f, 80f)
                lineTo(669f, 150f)
                lineTo(704f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 360f)
                lineTo(583f, 360f)
                quadTo(600f, 360f, 614.5f, 369f)
                quadTo(629f, 378f, 637f, 393f)
                lineTo(681f, 483f)
                lineTo(557f, 566f)
                lineTo(480f, 526f)
                lineTo(402f, 565f)
                lineTo(276f, 482f)
                close()
                moveTo(80f, 880f)
                lineTo(250f, 536f)
                lineTo(398f, 634f)
                lineTo(480f, 594f)
                lineTo(562f, 635f)
                lineTo(709f, 538f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _MountainFlag!!
    }

@Suppress("ObjectPropertyName")
private var _MountainFlag: ImageVector? = null
