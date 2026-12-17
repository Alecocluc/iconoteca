package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EMobiledata: ImageVector
    get() {
        if (_EMobiledata != null) {
            return _EMobiledata!!
        }
        _EMobiledata = ImageVector.Builder(
            name = "EMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 680f)
                quadTo(337.25f, 680f, 328.63f, 671.37f)
                quadTo(320f, 662.75f, 320f, 650f)
                lineTo(320f, 310f)
                quadTo(320f, 297.25f, 328.63f, 288.62f)
                quadTo(337.25f, 280f, 350f, 280f)
                lineTo(610f, 280f)
                quadTo(622.75f, 280f, 631.38f, 288.68f)
                quadTo(640f, 297.35f, 640f, 310.18f)
                quadTo(640f, 323f, 631.38f, 331.5f)
                quadTo(622.75f, 340f, 610f, 340f)
                lineTo(380f, 340f)
                lineTo(380f, 450f)
                lineTo(610f, 450f)
                quadTo(622.75f, 450f, 631.38f, 458.68f)
                quadTo(640f, 467.35f, 640f, 480.18f)
                quadTo(640f, 493f, 631.38f, 501.5f)
                quadTo(622.75f, 510f, 610f, 510f)
                lineTo(380f, 510f)
                lineTo(380f, 620f)
                lineTo(610f, 620f)
                quadTo(622.75f, 620f, 631.38f, 628.68f)
                quadTo(640f, 637.35f, 640f, 650.18f)
                quadTo(640f, 663f, 631.38f, 671.5f)
                quadTo(622.75f, 680f, 610f, 680f)
                lineTo(350f, 680f)
                close()
            }
        }.build()
        return _EMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _EMobiledata: ImageVector? = null
