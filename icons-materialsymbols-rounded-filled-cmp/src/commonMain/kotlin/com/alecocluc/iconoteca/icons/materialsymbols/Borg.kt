package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Borg: ImageVector
    get() {
        if (_Borg != null) {
            return _Borg!!
        }
        _Borg = ImageVector.Builder(
            name = "Borg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 872f)
                lineTo(150f, 700f)
                quadTo(135f, 692f, 127.5f, 678.2f)
                quadTo(120f, 664.41f, 120f, 648f)
                lineTo(120f, 510f)
                lineTo(326f, 510f)
                lineTo(326f, 603f)
                quadTo(326f, 615.75f, 334.63f, 624.37f)
                quadTo(343.25f, 633f, 356f, 633f)
                lineTo(450f, 633f)
                lineTo(450f, 872f)
                close()
                moveTo(120f, 450f)
                lineTo(120f, 312f)
                quadTo(120f, 295.59f, 127.5f, 281.8f)
                quadTo(135f, 268f, 150f, 260f)
                lineTo(450f, 88f)
                lineTo(450f, 327f)
                lineTo(356f, 327f)
                quadTo(343.25f, 327f, 334.63f, 335.62f)
                quadTo(326f, 344.25f, 326f, 357f)
                lineTo(326f, 450f)
                lineTo(120f, 450f)
                close()
                moveTo(386f, 573f)
                lineTo(386f, 387f)
                lineTo(573f, 387f)
                lineTo(573f, 573f)
                lineTo(386f, 573f)
                close()
                moveTo(510f, 872f)
                lineTo(510f, 633f)
                lineTo(603f, 633f)
                quadTo(615.75f, 633f, 624.38f, 624.37f)
                quadTo(633f, 615.75f, 633f, 603f)
                lineTo(633f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 648f)
                quadTo(840f, 664.34f, 832.13f, 678.09f)
                quadTo(824.25f, 691.83f, 810f, 700f)
                lineTo(510f, 872f)
                close()
                moveTo(633f, 450f)
                lineTo(633f, 357f)
                quadTo(633f, 344.25f, 624.38f, 335.62f)
                quadTo(615.75f, 327f, 603f, 327f)
                lineTo(510f, 327f)
                lineTo(510f, 88f)
                lineTo(810f, 260f)
                quadTo(824.25f, 268.17f, 832.13f, 281.91f)
                quadTo(840f, 295.66f, 840f, 312f)
                lineTo(840f, 450f)
                lineTo(633f, 450f)
                close()
            }
        }.build()
        return _Borg!!
    }

@Suppress("ObjectPropertyName")
private var _Borg: ImageVector? = null
