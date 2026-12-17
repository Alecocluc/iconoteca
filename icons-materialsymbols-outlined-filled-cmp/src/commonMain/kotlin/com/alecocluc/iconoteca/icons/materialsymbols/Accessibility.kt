package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Accessibility: ImageVector
    get() {
        if (_Accessibility != null) {
            return _Accessibility!!
        }
        _Accessibility = ImageVector.Builder(
            name = "Accessibility",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428.5f, 204.58f)
                quadTo(407f, 183.16f, 407f, 153.08f)
                quadTo(407f, 123f, 428.42f, 101.5f)
                quadTo(449.84f, 80f, 479.92f, 80f)
                quadTo(510f, 80f, 531.5f, 101.42f)
                quadTo(553f, 122.84f, 553f, 152.92f)
                quadTo(553f, 183f, 531.58f, 204.5f)
                quadTo(510.16f, 226f, 480.08f, 226f)
                quadTo(450f, 226f, 428.5f, 204.58f)
                close()
                moveTo(372f, 880f)
                lineTo(372f, 347f)
                lineTo(120f, 347f)
                lineTo(120f, 287f)
                lineTo(840f, 287f)
                lineTo(840f, 347f)
                lineTo(588f, 347f)
                lineTo(588f, 880f)
                lineTo(528f, 880f)
                lineTo(528f, 620f)
                lineTo(432f, 620f)
                lineTo(432f, 880f)
                lineTo(372f, 880f)
                close()
            }
        }.build()
        return _Accessibility!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility: ImageVector? = null
