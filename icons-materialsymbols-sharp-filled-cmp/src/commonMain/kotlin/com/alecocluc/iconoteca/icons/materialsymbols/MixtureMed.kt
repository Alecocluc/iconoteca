package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MixtureMed: ImageVector
    get() {
        if (_MixtureMed != null) {
            return _MixtureMed!!
        }
        _MixtureMed = ImageVector.Builder(
            name = "MixtureMed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 899f)
                lineTo(250f, 854f)
                lineTo(250f, 680f)
                lineTo(180f, 680f)
                quadTo(155.25f, 680f, 137.63f, 662.37f)
                quadTo(120f, 644.75f, 120f, 620f)
                lineTo(120f, 280f)
                lineTo(80f, 280f)
                lineTo(80f, 220f)
                lineTo(250f, 220f)
                lineTo(250f, 140f)
                lineTo(190f, 140f)
                lineTo(190f, 80f)
                lineTo(370f, 80f)
                lineTo(370f, 140f)
                lineTo(310f, 140f)
                lineTo(310f, 220f)
                lineTo(480f, 220f)
                lineTo(480f, 280f)
                lineTo(440f, 280f)
                lineTo(440f, 620f)
                quadTo(440f, 644.75f, 422.38f, 662.37f)
                quadTo(404.75f, 680f, 380f, 680f)
                lineTo(310f, 680f)
                lineTo(310f, 899f)
                close()
                moveTo(567f, 833f)
                quadTo(520f, 786f, 520f, 720f)
                lineTo(520f, 400f)
                quadTo(520f, 334f, 567f, 287f)
                quadTo(614f, 240f, 680f, 240f)
                quadTo(746f, 240f, 793f, 287f)
                quadTo(840f, 334f, 840f, 400f)
                lineTo(840f, 720f)
                quadTo(840f, 786f, 793f, 833f)
                quadTo(746f, 880f, 680f, 880f)
                quadTo(614f, 880f, 567f, 833f)
                close()
                moveTo(180f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 540f)
                lineTo(260f, 540f)
                lineTo(260f, 480f)
                lineTo(380f, 480f)
                lineTo(380f, 420f)
                lineTo(260f, 420f)
                lineTo(260f, 360f)
                lineTo(380f, 360f)
                lineTo(380f, 280f)
                lineTo(180f, 280f)
                lineTo(180f, 620f)
                close()
                moveTo(580f, 650f)
                lineTo(780f, 650f)
                lineTo(780f, 470f)
                lineTo(580f, 470f)
                lineTo(580f, 650f)
                close()
            }
        }.build()
        return _MixtureMed!!
    }

@Suppress("ObjectPropertyName")
private var _MixtureMed: ImageVector? = null
