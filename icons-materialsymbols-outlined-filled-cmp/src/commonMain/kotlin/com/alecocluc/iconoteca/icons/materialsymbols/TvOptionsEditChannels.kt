package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TvOptionsEditChannels: ImageVector
    get() {
        if (_TvOptionsEditChannels != null) {
            return _TvOptionsEditChannels!!
        }
        _TvOptionsEditChannels = ImageVector.Builder(
            name = "TvOptionsEditChannels",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 630f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 630f)
                lineTo(80f, 630f)
                close()
                moveTo(80f, 465f)
                lineTo(80f, 405f)
                lineTo(140f, 405f)
                lineTo(140f, 465f)
                lineTo(80f, 465f)
                close()
                moveTo(80f, 300f)
                lineTo(80f, 240f)
                lineTo(140f, 240f)
                lineTo(140f, 300f)
                lineTo(80f, 300f)
                close()
                moveTo(235f, 630f)
                lineTo(235f, 570f)
                lineTo(396f, 570f)
                lineTo(396f, 630f)
                lineTo(235f, 630f)
                close()
                moveTo(235f, 465f)
                lineTo(235f, 405f)
                lineTo(776f, 405f)
                lineTo(776f, 465f)
                lineTo(235f, 465f)
                close()
                moveTo(235f, 300f)
                lineTo(235f, 240f)
                lineTo(776f, 240f)
                lineTo(776f, 300f)
                lineTo(235f, 300f)
                close()
                moveTo(641f, 800f)
                lineTo(476f, 632f)
                lineTo(519f, 589f)
                lineTo(642f, 714f)
                lineTo(877f, 479f)
                lineTo(920f, 521f)
                lineTo(641f, 800f)
                close()
            }
        }.build()
        return _TvOptionsEditChannels!!
    }

@Suppress("ObjectPropertyName")
private var _TvOptionsEditChannels: ImageVector? = null
