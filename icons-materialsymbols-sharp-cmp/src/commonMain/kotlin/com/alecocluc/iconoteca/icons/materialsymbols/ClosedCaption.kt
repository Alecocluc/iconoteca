package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ClosedCaption: ImageVector
    get() {
        if (_ClosedCaption != null) {
            return _ClosedCaption!!
        }
        _ClosedCaption = ImageVector.Builder(
            name = "ClosedCaption",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(180f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 740f)
                close()
                moveTo(240f, 599f)
                lineTo(442f, 599f)
                lineTo(442f, 527f)
                lineTo(392f, 527f)
                lineTo(392f, 549f)
                lineTo(290f, 549f)
                lineTo(290f, 411f)
                lineTo(392f, 411f)
                lineTo(392f, 433f)
                lineTo(442f, 433f)
                lineTo(442f, 361f)
                lineTo(240f, 361f)
                lineTo(240f, 599f)
                close()
                moveTo(519f, 599f)
                lineTo(721f, 599f)
                lineTo(721f, 527f)
                lineTo(671f, 527f)
                lineTo(671f, 549f)
                lineTo(569f, 549f)
                lineTo(569f, 411f)
                lineTo(671f, 411f)
                lineTo(671f, 433f)
                lineTo(721f, 433f)
                lineTo(721f, 361f)
                lineTo(519f, 361f)
                lineTo(519f, 599f)
                close()
                moveTo(180f, 740f)
                lineTo(180f, 220f)
                lineTo(180f, 740f)
                close()
            }
        }.build()
        return _ClosedCaption!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaption: ImageVector? = null
