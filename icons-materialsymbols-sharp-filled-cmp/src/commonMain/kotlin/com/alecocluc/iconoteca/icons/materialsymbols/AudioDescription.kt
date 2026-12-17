package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AudioDescription: ImageVector
    get() {
        if (_AudioDescription != null) {
            return _AudioDescription!!
        }
        _AudioDescription = ImageVector.Builder(
            name = "AudioDescription",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(50f, 630f)
                lineTo(50f, 360f)
                lineTo(80f, 330f)
                lineTo(240f, 330f)
                lineTo(270f, 360f)
                lineTo(270f, 630f)
                lineTo(210f, 630f)
                lineTo(210f, 550f)
                lineTo(110f, 550f)
                lineTo(110f, 630f)
                lineTo(50f, 630f)
                close()
                moveTo(110f, 490f)
                lineTo(210f, 490f)
                lineTo(210f, 390f)
                lineTo(110f, 390f)
                lineTo(110f, 490f)
                close()
                moveTo(370f, 630f)
                lineTo(370f, 330f)
                lineTo(560f, 330f)
                lineTo(590f, 360f)
                lineTo(590f, 600f)
                lineTo(560f, 630f)
                lineTo(370f, 630f)
                close()
                moveTo(430f, 570f)
                lineTo(530f, 570f)
                lineTo(530f, 390f)
                lineTo(430f, 390f)
                lineTo(430f, 570f)
                close()
                moveTo(706f, 585f)
                lineTo(664f, 543f)
                quadTo(676f, 531f, 683f, 515f)
                quadTo(690f, 499f, 690f, 480.33f)
                quadTo(690f, 460.5f, 683f, 444.75f)
                quadTo(676f, 429f, 664f, 417f)
                lineTo(707f, 374f)
                quadTo(727f, 394f, 738.5f, 421.36f)
                quadTo(750f, 448.73f, 750f, 479.86f)
                quadTo(750f, 511f, 738f, 538f)
                quadTo(726f, 565f, 706f, 585f)
                close()
                moveTo(819f, 700f)
                lineTo(777f, 656f)
                quadTo(810.93f, 621.84f, 830.46f, 576.8f)
                quadTo(850f, 531.76f, 850f, 480f)
                quadTo(850f, 428f, 830.46f, 383.19f)
                quadTo(810.93f, 338.39f, 777f, 304f)
                lineTo(819f, 260f)
                quadTo(861f, 302f, 885.5f, 358.6f)
                quadTo(910f, 415.19f, 910f, 479.6f)
                quadTo(910f, 544f, 885.5f, 601f)
                quadTo(861f, 658f, 819f, 700f)
                close()
            }
        }.build()
        return _AudioDescription!!
    }

@Suppress("ObjectPropertyName")
private var _AudioDescription: ImageVector? = null
