package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Report: ImageVector
    get() {
        if (_Report != null) {
            return _Report!!
        }
        _Report = ImageVector.Builder(
            name = "Report",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 679f)
                quadTo(494f, 679f, 504.5f, 668.5f)
                quadTo(515f, 658f, 515f, 644f)
                quadTo(515f, 630f, 504.5f, 619.5f)
                quadTo(494f, 609f, 480f, 609f)
                quadTo(466f, 609f, 455.5f, 619.5f)
                quadTo(445f, 630f, 445f, 644f)
                quadTo(445f, 658f, 455.5f, 668.5f)
                quadTo(466f, 679f, 480f, 679f)
                close()
                moveTo(450f, 535f)
                lineTo(510f, 535f)
                lineTo(510f, 272f)
                lineTo(450f, 272f)
                lineTo(450f, 535f)
                close()
                moveTo(330f, 840f)
                lineTo(120f, 630f)
                lineTo(120f, 330f)
                lineTo(330f, 120f)
                lineTo(630f, 120f)
                lineTo(840f, 330f)
                lineTo(840f, 630f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(355f, 780f)
                lineTo(605f, 780f)
                lineTo(780f, 605f)
                lineTo(780f, 355f)
                lineTo(605f, 180f)
                lineTo(355f, 180f)
                lineTo(180f, 355f)
                lineTo(180f, 605f)
                lineTo(355f, 780f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Report!!
    }

@Suppress("ObjectPropertyName")
private var _Report: ImageVector? = null
