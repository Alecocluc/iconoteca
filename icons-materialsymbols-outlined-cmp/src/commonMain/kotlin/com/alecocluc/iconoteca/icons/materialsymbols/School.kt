package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.School: ImageVector
    get() {
        if (_School != null) {
            return _School!!
        }
        _School = ImageVector.Builder(
            name = "School",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479f, 840f)
                lineTo(189f, 681f)
                lineTo(189f, 441f)
                lineTo(40f, 360f)
                lineTo(479f, 120f)
                lineTo(920f, 360f)
                lineTo(920f, 677f)
                lineTo(860f, 677f)
                lineTo(860f, 395f)
                lineTo(769f, 441f)
                lineTo(769f, 681f)
                lineTo(479f, 840f)
                close()
                moveTo(479f, 532f)
                lineTo(794f, 360f)
                lineTo(479f, 191f)
                lineTo(166f, 360f)
                lineTo(479f, 532f)
                close()
                moveTo(479f, 772f)
                lineTo(709f, 645f)
                lineTo(709f, 477f)
                lineTo(479f, 600f)
                lineTo(249f, 475f)
                lineTo(249f, 645f)
                lineTo(479f, 772f)
                close()
                moveTo(480f, 532f)
                close()
                moveTo(479f, 606f)
                close()
                moveTo(479f, 606f)
                close()
            }
        }.build()
        return _School!!
    }

@Suppress("ObjectPropertyName")
private var _School: ImageVector? = null
