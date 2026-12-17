package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Lightbulb: ImageVector
    get() {
        if (_Lightbulb != null) {
            return _Lightbulb!!
        }
        _Lightbulb = ImageVector.Builder(
            name = "Lightbulb",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(422.5f, 856.5f)
                quadTo(399f, 833f, 399f, 799f)
                lineTo(561f, 799f)
                quadTo(561f, 833f, 537.5f, 856.5f)
                quadTo(514f, 880f, 480f, 880f)
                quadTo(446f, 880f, 422.5f, 856.5f)
                close()
                moveTo(348f, 737f)
                quadTo(335f, 737f, 326.5f, 728.5f)
                quadTo(318f, 720f, 318f, 707f)
                quadTo(318f, 694f, 326.5f, 685.5f)
                quadTo(335f, 677f, 348f, 677f)
                lineTo(612f, 677f)
                quadTo(625f, 677f, 633.5f, 685.5f)
                quadTo(642f, 694f, 642f, 707f)
                quadTo(642f, 720f, 633.5f, 728.5f)
                quadTo(625f, 737f, 612f, 737f)
                lineTo(348f, 737f)
                close()
                moveTo(323f, 616f)
                quadTo(257f, 573f, 218.5f, 508.5f)
                quadTo(180f, 444f, 180f, 363f)
                quadTo(180f, 241f, 269f, 152f)
                quadTo(358f, 63f, 480f, 63f)
                quadTo(602f, 63f, 691f, 152f)
                quadTo(780f, 241f, 780f, 363f)
                quadTo(780f, 444f, 742f, 508.5f)
                quadTo(704f, 573f, 637f, 616f)
                lineTo(323f, 616f)
                close()
                moveTo(345f, 556f)
                lineTo(616f, 556f)
                quadTo(664f, 524f, 692f, 473f)
                quadTo(720f, 422f, 720f, 363f)
                quadTo(720f, 264f, 649.5f, 193.5f)
                quadTo(579f, 123f, 480f, 123f)
                quadTo(381f, 123f, 310.5f, 193.5f)
                quadTo(240f, 264f, 240f, 363f)
                quadTo(240f, 422f, 268f, 473f)
                quadTo(296f, 524f, 345f, 556f)
                close()
                moveTo(480f, 556f)
                close()
            }
        }.build()
        return _Lightbulb!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb: ImageVector? = null
