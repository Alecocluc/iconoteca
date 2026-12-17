package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FilterCenterFocus: ImageVector
    get() {
        if (_FilterCenterFocus != null) {
            return _FilterCenterFocus!!
        }
        _FilterCenterFocus = ImageVector.Builder(
            name = "FilterCenterFocus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(405.5f, 554.5f)
                quadTo(376f, 525f, 376f, 480f)
                quadTo(376f, 435f, 405.5f, 405.5f)
                quadTo(435f, 376f, 480f, 376f)
                quadTo(525f, 376f, 554.5f, 405.5f)
                quadTo(584f, 435f, 584f, 480f)
                quadTo(584f, 525f, 554.5f, 554.5f)
                quadTo(525f, 584f, 480f, 584f)
                quadTo(435f, 584f, 405.5f, 554.5f)
                close()
                moveTo(511f, 511f)
                quadTo(524f, 498f, 524f, 480f)
                quadTo(524f, 462f, 511f, 449f)
                quadTo(498f, 436f, 480f, 436f)
                quadTo(462f, 436f, 449f, 449f)
                quadTo(436f, 462f, 436f, 480f)
                quadTo(436f, 498f, 449f, 511f)
                quadTo(462f, 524f, 480f, 524f)
                quadTo(498f, 524f, 511f, 511f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 608f)
                lineTo(180f, 608f)
                lineTo(180f, 780f)
                lineTo(352f, 780f)
                lineTo(352f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(608f, 840f)
                lineTo(608f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 608f)
                lineTo(840f, 608f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(608f, 840f)
                close()
                moveTo(120f, 352f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(352f, 120f)
                lineTo(352f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 352f)
                lineTo(120f, 352f)
                close()
                moveTo(780f, 352f)
                lineTo(780f, 180f)
                lineTo(608f, 180f)
                lineTo(608f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 352f)
                lineTo(780f, 352f)
                close()
            }
        }.build()
        return _FilterCenterFocus!!
    }

@Suppress("ObjectPropertyName")
private var _FilterCenterFocus: ImageVector? = null
