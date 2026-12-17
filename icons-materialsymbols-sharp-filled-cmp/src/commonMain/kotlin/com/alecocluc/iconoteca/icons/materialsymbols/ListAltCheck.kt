package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ListAltCheck: ImageVector
    get() {
        if (_ListAltCheck != null) {
            return _ListAltCheck!!
        }
        _ListAltCheck = ImageVector.Builder(
            name = "ListAltCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 572f)
                lineTo(702f, 710f)
                lineTo(613f, 622f)
                lineTo(488f, 750f)
                lineTo(577f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(270f, 510f)
                lineTo(330f, 510f)
                lineTo(330f, 450f)
                lineTo(270f, 450f)
                lineTo(270f, 510f)
                close()
                moveTo(270f, 346f)
                lineTo(330f, 346f)
                lineTo(330f, 286f)
                lineTo(270f, 286f)
                lineTo(270f, 346f)
                close()
                moveTo(432f, 510f)
                lineTo(676f, 510f)
                lineTo(676f, 450f)
                lineTo(432f, 450f)
                lineTo(432f, 510f)
                close()
                moveTo(432f, 346f)
                lineTo(676f, 346f)
                lineTo(676f, 286f)
                lineTo(432f, 286f)
                lineTo(432f, 346f)
                close()
                moveTo(702f, 880f)
                lineTo(572f, 750f)
                lineTo(614f, 707f)
                lineTo(702f, 795f)
                lineTo(877f, 620f)
                lineTo(920f, 662f)
                lineTo(702f, 880f)
                close()
            }
        }.build()
        return _ListAltCheck!!
    }

@Suppress("ObjectPropertyName")
private var _ListAltCheck: ImageVector? = null
