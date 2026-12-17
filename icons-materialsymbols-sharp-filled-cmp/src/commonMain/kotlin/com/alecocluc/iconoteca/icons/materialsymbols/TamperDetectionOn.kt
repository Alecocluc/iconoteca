package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TamperDetectionOn: ImageVector
    get() {
        if (_TamperDetectionOn != null) {
            return _TamperDetectionOn!!
        }
        _TamperDetectionOn = ImageVector.Builder(
            name = "TamperDetectionOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 750f)
                lineTo(440f, 350f)
                lineTo(80f, 350f)
                lineTo(80f, 110f)
                lineTo(720f, 110f)
                lineTo(720f, 385f)
                lineTo(880f, 225f)
                lineTo(880f, 635f)
                lineTo(720f, 475f)
                lineTo(720f, 750f)
                lineTo(440f, 750f)
                close()
                moveTo(360f, 799f)
                lineTo(129f, 799f)
                lineTo(8f, 678f)
                lineTo(42f, 647f)
                lineTo(110f, 715f)
                lineTo(110f, 449f)
                lineTo(150f, 449f)
                lineTo(150f, 589f)
                lineTo(180f, 589f)
                lineTo(180f, 389f)
                lineTo(220f, 389f)
                lineTo(220f, 589f)
                lineTo(250f, 589f)
                lineTo(250f, 429f)
                lineTo(290f, 429f)
                lineTo(290f, 589f)
                lineTo(320f, 589f)
                lineTo(320f, 469f)
                lineTo(360f, 469f)
                lineTo(360f, 799f)
                close()
            }
        }.build()
        return _TamperDetectionOn!!
    }

@Suppress("ObjectPropertyName")
private var _TamperDetectionOn: ImageVector? = null
