package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EmergencyRecording: ImageVector
    get() {
        if (_EmergencyRecording != null) {
            return _EmergencyRecording!!
        }
        _EmergencyRecording = ImageVector.Builder(
            name = "EmergencyRecording",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 670f)
                lineTo(430f, 670f)
                lineTo(430f, 532f)
                lineTo(556f, 604f)
                lineTo(586f, 553f)
                lineTo(460f, 480f)
                lineTo(586f, 407f)
                lineTo(556f, 356f)
                lineTo(430f, 428f)
                lineTo(430f, 290f)
                lineTo(370f, 290f)
                lineTo(370f, 428f)
                lineTo(244f, 356f)
                lineTo(214f, 407f)
                lineTo(340f, 480f)
                lineTo(214f, 553f)
                lineTo(244f, 604f)
                lineTo(370f, 532f)
                lineTo(370f, 670f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(660f, 160f)
                quadTo(684f, 160f, 702f, 178f)
                quadTo(720f, 196f, 720f, 220f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 740f)
                quadTo(720f, 764f, 702f, 782f)
                quadTo(684f, 800f, 660f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(660f, 740f)
                lineTo(660f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _EmergencyRecording!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyRecording: ImageVector? = null
