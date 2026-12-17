package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.VideoCall: ImageVector
    get() {
        if (_VideoCall != null) {
            return _VideoCall!!
        }
        _VideoCall = ImageVector.Builder(
            name = "VideoCall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 800f)
                lineTo(80f, 800f)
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
                moveTo(372f, 640f)
                lineTo(432f, 640f)
                lineTo(432f, 508f)
                lineTo(564f, 508f)
                lineTo(564f, 448f)
                lineTo(432f, 448f)
                lineTo(432f, 316f)
                lineTo(372f, 316f)
                lineTo(372f, 448f)
                lineTo(240f, 448f)
                lineTo(240f, 508f)
                lineTo(372f, 508f)
                lineTo(372f, 640f)
                close()
            }
        }.build()
        return _VideoCall!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCall: ImageVector? = null
