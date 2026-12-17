package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FullCoverage: ImageVector
    get() {
        if (_FullCoverage != null) {
            return _FullCoverage!!
        }
        _FullCoverage = ImageVector.Builder(
            name = "FullCoverage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 291f)
                lineTo(140f, 291f)
                lineTo(140f, 780f)
                lineTo(754f, 780f)
                lineTo(754f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(309f, 669f)
                quadTo(285f, 669f, 267f, 651f)
                quadTo(249f, 633f, 249f, 609f)
                lineTo(249f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 609f)
                quadTo(920f, 633f, 902f, 651f)
                quadTo(884f, 669f, 860f, 669f)
                lineTo(309f, 669f)
                close()
                moveTo(309f, 609f)
                lineTo(860f, 609f)
                lineTo(860f, 180f)
                lineTo(309f, 180f)
                lineTo(309f, 609f)
                close()
                moveTo(395f, 478f)
                lineTo(563f, 478f)
                lineTo(563f, 263f)
                lineTo(395f, 263f)
                lineTo(395f, 478f)
                close()
                moveTo(606f, 478f)
                lineTo(774f, 478f)
                lineTo(774f, 390f)
                lineTo(606f, 390f)
                lineTo(606f, 478f)
                close()
                moveTo(606f, 351f)
                lineTo(774f, 351f)
                lineTo(774f, 263f)
                lineTo(606f, 263f)
                lineTo(606f, 351f)
                close()
                moveTo(309f, 609f)
                lineTo(309f, 180f)
                lineTo(309f, 609f)
                close()
            }
        }.build()
        return _FullCoverage!!
    }

@Suppress("ObjectPropertyName")
private var _FullCoverage: ImageVector? = null
