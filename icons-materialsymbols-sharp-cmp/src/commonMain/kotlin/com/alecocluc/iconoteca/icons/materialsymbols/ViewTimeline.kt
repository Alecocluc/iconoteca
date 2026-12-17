package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewTimeline: ImageVector
    get() {
        if (_ViewTimeline != null) {
            return _ViewTimeline!!
        }
        _ViewTimeline = ImageVector.Builder(
            name = "ViewTimeline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 681f)
                lineTo(470f, 681f)
                lineTo(470f, 621f)
                lineTo(250f, 621f)
                lineTo(250f, 681f)
                close()
                moveTo(490f, 339f)
                lineTo(710f, 339f)
                lineTo(710f, 279f)
                lineTo(490f, 279f)
                lineTo(490f, 339f)
                close()
                moveTo(370f, 510f)
                lineTo(590f, 510f)
                lineTo(590f, 450f)
                lineTo(370f, 450f)
                lineTo(370f, 510f)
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
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _ViewTimeline!!
    }

@Suppress("ObjectPropertyName")
private var _ViewTimeline: ImageVector? = null
