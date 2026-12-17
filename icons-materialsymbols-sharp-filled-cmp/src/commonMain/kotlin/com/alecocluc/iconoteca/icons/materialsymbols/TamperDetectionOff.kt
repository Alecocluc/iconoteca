package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TamperDetectionOff: ImageVector
    get() {
        if (_TamperDetectionOff != null) {
            return _TamperDetectionOff!!
        }
        _TamperDetectionOff = ImageVector.Builder(
            name = "TamperDetectionOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(129f, 850f)
                lineTo(8f, 729f)
                lineTo(45f, 701f)
                lineTo(110f, 766f)
                lineTo(110f, 500f)
                lineTo(150f, 500f)
                lineTo(150f, 640f)
                lineTo(180f, 640f)
                lineTo(180f, 440f)
                lineTo(220f, 440f)
                lineTo(220f, 640f)
                lineTo(250f, 640f)
                lineTo(250f, 480f)
                lineTo(290f, 480f)
                lineTo(290f, 640f)
                lineTo(320f, 640f)
                lineTo(320f, 520f)
                lineTo(360f, 520f)
                lineTo(360f, 850f)
                lineTo(129f, 850f)
                close()
                moveTo(848f, 933f)
                lineTo(715f, 800f)
                lineTo(440f, 800f)
                lineTo(440f, 525f)
                lineTo(315f, 400f)
                lineTo(80f, 400f)
                lineTo(80f, 165f)
                lineTo(39f, 124f)
                lineTo(81f, 82f)
                lineTo(890f, 891f)
                lineTo(848f, 933f)
                close()
                moveTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 636f)
                lineTo(244f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                close()
            }
        }.build()
        return _TamperDetectionOff!!
    }

@Suppress("ObjectPropertyName")
private var _TamperDetectionOff: ImageVector? = null
