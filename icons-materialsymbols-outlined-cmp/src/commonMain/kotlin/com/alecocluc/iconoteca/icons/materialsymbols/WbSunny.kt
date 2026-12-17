package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WbSunny: ImageVector
    get() {
        if (_WbSunny != null) {
            return _WbSunny!!
        }
        _WbSunny = ImageVector.Builder(
            name = "WbSunny",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 150f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 150f)
                lineTo(450f, 150f)
                close()
                moveTo(450f, 920f)
                lineTo(450f, 810f)
                lineTo(510f, 810f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
                moveTo(810f, 510f)
                lineTo(810f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                lineTo(810f, 510f)
                close()
                moveTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(150f, 450f)
                lineTo(150f, 510f)
                lineTo(40f, 510f)
                close()
                moveTo(742f, 260f)
                lineTo(699f, 217f)
                lineTo(765f, 151f)
                lineTo(808f, 194f)
                lineTo(742f, 260f)
                close()
                moveTo(195f, 809f)
                lineTo(152f, 766f)
                lineTo(218f, 700f)
                lineTo(261f, 743f)
                lineTo(195f, 809f)
                close()
                moveTo(765f, 809f)
                lineTo(699f, 743f)
                lineTo(742f, 700f)
                lineTo(808f, 766f)
                lineTo(765f, 809f)
                close()
                moveTo(218f, 260f)
                lineTo(152f, 194f)
                lineTo(195f, 151f)
                lineTo(261f, 217f)
                lineTo(218f, 260f)
                close()
                moveTo(320.5f, 639.5f)
                quadTo(255f, 574f, 255f, 480f)
                quadTo(255f, 386f, 320.5f, 320.5f)
                quadTo(386f, 255f, 480f, 255f)
                quadTo(574f, 255f, 639.5f, 320.5f)
                quadTo(705f, 386f, 705f, 480f)
                quadTo(705f, 574f, 639.5f, 639.5f)
                quadTo(574f, 705f, 480f, 705f)
                quadTo(386f, 705f, 320.5f, 639.5f)
                close()
                moveTo(597f, 597f)
                quadTo(645f, 549f, 645f, 480f)
                quadTo(645f, 411f, 597f, 363f)
                quadTo(549f, 315f, 480f, 315f)
                quadTo(411f, 315f, 363f, 363f)
                quadTo(315f, 411f, 315f, 480f)
                quadTo(315f, 549f, 363f, 597f)
                quadTo(411f, 645f, 480f, 645f)
                quadTo(549f, 645f, 597f, 597f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _WbSunny!!
    }

@Suppress("ObjectPropertyName")
private var _WbSunny: ImageVector? = null
