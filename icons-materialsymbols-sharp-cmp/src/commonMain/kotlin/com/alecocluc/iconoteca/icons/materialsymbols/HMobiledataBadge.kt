package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HMobiledataBadge: ImageVector
    get() {
        if (_HMobiledataBadge != null) {
            return _HMobiledataBadge!!
        }
        _HMobiledataBadge = ImageVector.Builder(
            name = "HMobiledataBadge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 680f)
                lineTo(380f, 680f)
                lineTo(380f, 510f)
                lineTo(580f, 510f)
                lineTo(580f, 680f)
                lineTo(640f, 680f)
                lineTo(640f, 280f)
                lineTo(580f, 280f)
                lineTo(580f, 450f)
                lineTo(380f, 450f)
                lineTo(380f, 280f)
                lineTo(320f, 280f)
                lineTo(320f, 680f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _HMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _HMobiledataBadge: ImageVector? = null
