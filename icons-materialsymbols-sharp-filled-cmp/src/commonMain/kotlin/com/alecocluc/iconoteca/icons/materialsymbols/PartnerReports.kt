package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PartnerReports: ImageVector
    get() {
        if (_PartnerReports != null) {
            return _PartnerReports!!
        }
        _PartnerReports = ImageVector.Builder(
            name = "PartnerReports",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 520f)
                lineTo(451f, 120f)
                lineTo(511f, 120f)
                lineTo(511f, 520f)
                lineTo(451f, 520f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 637f)
                lineTo(180f, 637f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 637f)
                lineTo(840f, 637f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(451f, 680f)
                lineTo(451f, 620f)
                lineTo(511f, 620f)
                lineTo(511f, 680f)
                lineTo(451f, 680f)
                close()
            }
        }.build()
        return _PartnerReports!!
    }

@Suppress("ObjectPropertyName")
private var _PartnerReports: ImageVector? = null
