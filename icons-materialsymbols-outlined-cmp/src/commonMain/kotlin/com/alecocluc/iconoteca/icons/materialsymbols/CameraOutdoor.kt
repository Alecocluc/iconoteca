package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CameraOutdoor: ImageVector
    get() {
        if (_CameraOutdoor != null) {
            return _CameraOutdoor!!
        }
        _CameraOutdoor = ImageVector.Builder(
            name = "CameraOutdoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 750f)
                quadTo(496f, 750f, 485.5f, 739.5f)
                quadTo(475f, 729f, 475f, 715f)
                lineTo(475f, 545f)
                quadTo(475f, 531f, 485.5f, 520.5f)
                quadTo(496f, 510f, 510f, 510f)
                lineTo(685f, 510f)
                quadTo(699f, 510f, 709.5f, 520.5f)
                quadTo(720f, 531f, 720f, 545f)
                lineTo(720f, 600f)
                lineTo(800f, 554f)
                lineTo(800f, 706f)
                lineTo(720f, 660f)
                lineTo(720f, 715f)
                quadTo(720f, 729f, 709.5f, 739.5f)
                quadTo(699f, 750f, 685f, 750f)
                lineTo(510f, 750f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 480f)
                lineTo(740f, 480f)
                lineTo(740f, 390f)
                lineTo(480f, 195f)
                lineTo(220f, 390f)
                lineTo(220f, 780f)
                lineTo(800f, 780f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _CameraOutdoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOutdoor: ImageVector? = null
