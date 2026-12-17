package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DecimalDecrease: ImageVector
    get() {
        if (_DecimalDecrease != null) {
            return _DecimalDecrease!!
        }
        _DecimalDecrease = ImageVector.Builder(
            name = "DecimalDecrease",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(626f, 866f)
                lineTo(480f, 720f)
                lineTo(626f, 574f)
                lineTo(668f, 616f)
                lineTo(595f, 690f)
                lineTo(880f, 690f)
                lineTo(880f, 750f)
                lineTo(595f, 750f)
                lineTo(668f, 824f)
                lineTo(626f, 866f)
                close()
                moveTo(80f, 520f)
                lineTo(80f, 420f)
                lineTo(180f, 420f)
                lineTo(180f, 520f)
                lineTo(80f, 520f)
                close()
                moveTo(281f, 479f)
                quadTo(240f, 438f, 240f, 380f)
                lineTo(240f, 220f)
                quadTo(240f, 162f, 281f, 121f)
                quadTo(322f, 80f, 380f, 80f)
                quadTo(438f, 80f, 479f, 121f)
                quadTo(520f, 162f, 520f, 220f)
                lineTo(520f, 380f)
                quadTo(520f, 438f, 479f, 479f)
                quadTo(438f, 520f, 380f, 520f)
                quadTo(322f, 520f, 281f, 479f)
                close()
                moveTo(436.5f, 436.67f)
                quadTo(460f, 413.33f, 460f, 380f)
                lineTo(460f, 220f)
                quadTo(460f, 186.67f, 436.74f, 163.33f)
                quadTo(413.47f, 140f, 380.24f, 140f)
                quadTo(347f, 140f, 323.5f, 163.33f)
                quadTo(300f, 186.67f, 300f, 220f)
                lineTo(300f, 380f)
                quadTo(300f, 413.33f, 323.26f, 436.67f)
                quadTo(346.53f, 460f, 379.76f, 460f)
                quadTo(413f, 460f, 436.5f, 436.67f)
                close()
            }
        }.build()
        return _DecimalDecrease!!
    }

@Suppress("ObjectPropertyName")
private var _DecimalDecrease: ImageVector? = null
