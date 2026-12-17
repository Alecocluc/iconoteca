package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.GMobiledataBadge: ImageVector
    get() {
        if (_GMobiledataBadge != null) {
            return _GMobiledataBadge!!
        }
        _GMobiledataBadge = ImageVector.Builder(
            name = "GMobiledataBadge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 680f)
                lineTo(640f, 680f)
                lineTo(640f, 448f)
                lineTo(513f, 448f)
                lineTo(513f, 508f)
                lineTo(581f, 508f)
                lineTo(581f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 340f)
                lineTo(640f, 340f)
                lineTo(640f, 280f)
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
        return _GMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _GMobiledataBadge: ImageVector? = null
