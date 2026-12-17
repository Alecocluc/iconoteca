package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FontDownloadOff: ImageVector
    get() {
        if (_FontDownloadOff != null) {
            return _FontDownloadOff!!
        }
        _FontDownloadOff = ImageVector.Builder(
            name = "FontDownloadOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(510f, 596f)
                lineTo(579f, 579f)
                lineTo(848f, 848f)
                quadTo(840f, 862f, 825.5f, 871f)
                quadTo(811f, 880f, 794f, 880f)
                lineTo(144f, 880f)
                quadTo(118f, 880f, 99f, 861.5f)
                quadTo(80f, 843f, 80f, 817f)
                lineTo(80f, 166f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(880f, 794f)
                lineTo(628f, 542f)
                lineTo(512f, 240f)
                lineTo(447f, 240f)
                lineTo(414f, 328f)
                lineTo(166f, 80f)
                lineTo(817f, 80f)
                quadTo(843f, 80f, 861.5f, 99f)
                quadTo(880f, 118f, 880f, 144f)
                lineTo(880f, 794f)
                close()
                moveTo(264f, 720f)
                lineTo(331f, 720f)
                lineTo(376f, 596f)
                lineTo(510f, 596f)
                lineTo(455f, 541f)
                lineTo(397f, 541f)
                lineTo(412f, 498f)
                lineTo(366f, 452f)
                lineTo(264f, 720f)
                close()
                moveTo(479f, 311f)
                lineTo(481f, 311f)
                lineTo(528f, 442f)
                lineTo(457f, 371f)
                lineTo(479f, 311f)
                close()
                moveTo(630f, 720f)
                lineTo(696f, 720f)
                lineTo(681f, 681f)
                lineTo(579f, 579f)
                lineTo(630f, 720f)
                close()
            }
        }.build()
        return _FontDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FontDownloadOff: ImageVector? = null
