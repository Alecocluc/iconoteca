package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FamilyStar: ImageVector
    get() {
        if (_FamilyStar != null) {
            return _FamilyStar!!
        }
        _FamilyStar = ImageVector.Builder(
            name = "FamilyStar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(565.5f, 611.5f)
                quadTo(603f, 583f, 620f, 538f)
                lineTo(340f, 538f)
                quadTo(357f, 583f, 394.5f, 611.5f)
                quadTo(432f, 640f, 480f, 640f)
                quadTo(528f, 640f, 565.5f, 611.5f)
                close()
                moveTo(422.5f, 462.5f)
                quadTo(440f, 445f, 440f, 420f)
                quadTo(440f, 395f, 422.5f, 377.5f)
                quadTo(405f, 360f, 380f, 360f)
                quadTo(355f, 360f, 337.5f, 377.5f)
                quadTo(320f, 395f, 320f, 420f)
                quadTo(320f, 445f, 337.5f, 462.5f)
                quadTo(355f, 480f, 380f, 480f)
                quadTo(405f, 480f, 422.5f, 462.5f)
                close()
                moveTo(622.5f, 462.5f)
                quadTo(640f, 445f, 640f, 420f)
                quadTo(640f, 395f, 622.5f, 377.5f)
                quadTo(605f, 360f, 580f, 360f)
                quadTo(555f, 360f, 537.5f, 377.5f)
                quadTo(520f, 395f, 520f, 420f)
                quadTo(520f, 445f, 537.5f, 462.5f)
                quadTo(555f, 480f, 580f, 480f)
                quadTo(605f, 480f, 622.5f, 462.5f)
                close()
                moveTo(307f, 259f)
                lineTo(480f, 34f)
                lineTo(653f, 259f)
                lineTo(923f, 350f)
                lineTo(753f, 593f)
                lineTo(759f, 863f)
                lineTo(480f, 785f)
                lineTo(201f, 863f)
                lineTo(207f, 592f)
                lineTo(38f, 350f)
                lineTo(307f, 259f)
                close()
                moveTo(343f, 311f)
                lineTo(134f, 381f)
                lineTo(268f, 575f)
                lineTo(263f, 782f)
                lineTo(480f, 722f)
                lineTo(697f, 783f)
                lineTo(692f, 575f)
                lineTo(826f, 383f)
                lineTo(617f, 311f)
                lineTo(480f, 133f)
                lineTo(343f, 311f)
                close()
                moveTo(480f, 458f)
                close()
            }
        }.build()
        return _FamilyStar!!
    }

@Suppress("ObjectPropertyName")
private var _FamilyStar: ImageVector? = null
