package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PartnerReports: ImageVector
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
                moveTo(460f, 671.37f)
                quadTo(451f, 662.75f, 451f, 650f)
                quadTo(451f, 638f, 460f, 629f)
                quadTo(469f, 620f, 481f, 620f)
                quadTo(493f, 620f, 502f, 629f)
                quadTo(511f, 638f, 511f, 650.5f)
                quadTo(511f, 663f, 502f, 671.5f)
                quadTo(493f, 680f, 481f, 680f)
                quadTo(469f, 680f, 460f, 671.37f)
                close()
                moveTo(459.5f, 511.37f)
                quadTo(451f, 502.75f, 451f, 490f)
                lineTo(451f, 150f)
                quadTo(451f, 137.25f, 459.68f, 128.62f)
                quadTo(468.35f, 120f, 481.18f, 120f)
                quadTo(494f, 120f, 502.5f, 128.62f)
                quadTo(511f, 137.25f, 511f, 150f)
                lineTo(511f, 490f)
                quadTo(511f, 502.75f, 502.32f, 511.37f)
                quadTo(493.65f, 520f, 480.82f, 520f)
                quadTo(468f, 520f, 459.5f, 511.37f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 667f)
                quadTo(120f, 654.25f, 128.68f, 645.62f)
                quadTo(137.35f, 637f, 150.18f, 637f)
                quadTo(163f, 637f, 171.5f, 645.62f)
                quadTo(180f, 654.25f, 180f, 667f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 667f)
                quadTo(780f, 654.25f, 788.68f, 645.62f)
                quadTo(797.35f, 637f, 810.18f, 637f)
                quadTo(823f, 637f, 831.5f, 645.62f)
                quadTo(840f, 654.25f, 840f, 667f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _PartnerReports!!
    }

@Suppress("ObjectPropertyName")
private var _PartnerReports: ImageVector? = null
