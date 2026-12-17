package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ReportOff: ImageVector
    get() {
        if (_ReportOff != null) {
            return _ReportOff!!
        }
        _ReportOff = ImageVector.Builder(
            name = "ReportOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(834f, 931f)
                lineTo(687f, 784f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                lineTo(120f, 630f)
                lineTo(120f, 330f)
                lineTo(177f, 274f)
                lineTo(29f, 126f)
                lineTo(71f, 84f)
                lineTo(876f, 889f)
                lineTo(834f, 931f)
                close()
                moveTo(771f, 699f)
                lineTo(510f, 438f)
                lineTo(510f, 272f)
                lineTo(450f, 272f)
                lineTo(450f, 378f)
                lineTo(261f, 189f)
                lineTo(330f, 120f)
                lineTo(630f, 120f)
                lineTo(840f, 330f)
                lineTo(840f, 630f)
                lineTo(771f, 699f)
                close()
                moveTo(480f, 679f)
                quadTo(494f, 679f, 504.5f, 668.5f)
                quadTo(515f, 658f, 515f, 644f)
                quadTo(515f, 636f, 512.5f, 630f)
                quadTo(510f, 624f, 505f, 619f)
                quadTo(500f, 614f, 494f, 611.5f)
                quadTo(488f, 609f, 480f, 609f)
                quadTo(466f, 609f, 455.5f, 619.5f)
                quadTo(445f, 630f, 445f, 644f)
                quadTo(445f, 658f, 455.5f, 668.5f)
                quadTo(466f, 679f, 480f, 679f)
                close()
            }
        }.build()
        return _ReportOff!!
    }

@Suppress("ObjectPropertyName")
private var _ReportOff: ImageVector? = null
