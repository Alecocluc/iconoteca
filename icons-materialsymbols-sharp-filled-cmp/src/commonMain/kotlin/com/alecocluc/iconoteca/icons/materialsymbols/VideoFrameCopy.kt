package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VideoFrameCopy: ImageVector
    get() {
        if (_VideoFrameCopy != null) {
            return _VideoFrameCopy!!
        }
        _VideoFrameCopy = ImageVector.Builder(
            name = "VideoFrameCopy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(40f, 260f)
                lineTo(100f, 260f)
                lineTo(100f, 780f)
                lineTo(800f, 780f)
                lineTo(800f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(860f, 310f)
                lineTo(860f, 180f)
                lineTo(730f, 180f)
                lineTo(730f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 310f)
                lineTo(860f, 310f)
                close()
                moveTo(160f, 310f)
                lineTo(160f, 120f)
                lineTo(350f, 120f)
                lineTo(350f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 310f)
                lineTo(160f, 310f)
                close()
                moveTo(730f, 720f)
                lineTo(730f, 660f)
                lineTo(860f, 660f)
                lineTo(860f, 530f)
                lineTo(920f, 530f)
                lineTo(920f, 720f)
                lineTo(730f, 720f)
                close()
                moveTo(160f, 720f)
                lineTo(160f, 530f)
                lineTo(220f, 530f)
                lineTo(220f, 660f)
                lineTo(350f, 660f)
                lineTo(350f, 720f)
                lineTo(160f, 720f)
                close()
                moveTo(470f, 568f)
                lineTo(701f, 419f)
                lineTo(470f, 271f)
                lineTo(470f, 568f)
                close()
            }
        }.build()
        return _VideoFrameCopy!!
    }

@Suppress("ObjectPropertyName")
private var _VideoFrameCopy: ImageVector? = null
