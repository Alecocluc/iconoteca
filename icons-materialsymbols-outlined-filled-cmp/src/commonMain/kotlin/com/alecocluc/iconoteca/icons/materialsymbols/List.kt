package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.List: ImageVector
    get() {
        if (_List != null) {
            return _List!!
        }
        _List = ImageVector.Builder(
            name = "List",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 340f)
                lineTo(290f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 340f)
                lineTo(290f, 340f)
                close()
                moveTo(290f, 510f)
                lineTo(290f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(290f, 510f)
                close()
                moveTo(290f, 680f)
                lineTo(290f, 620f)
                lineTo(840f, 620f)
                lineTo(840f, 680f)
                lineTo(290f, 680f)
                close()
                moveTo(150f, 340f)
                quadTo(138f, 340f, 129f, 331f)
                quadTo(120f, 322f, 120f, 309.5f)
                quadTo(120f, 297f, 129f, 288.5f)
                quadTo(138f, 280f, 150.5f, 280f)
                quadTo(163f, 280f, 171.5f, 288.62f)
                quadTo(180f, 297.25f, 180f, 310f)
                quadTo(180f, 322f, 171.38f, 331f)
                quadTo(162.75f, 340f, 150f, 340f)
                close()
                moveTo(150f, 510f)
                quadTo(138f, 510f, 129f, 501f)
                quadTo(120f, 492f, 120f, 479.5f)
                quadTo(120f, 467f, 129f, 458.5f)
                quadTo(138f, 450f, 150.5f, 450f)
                quadTo(163f, 450f, 171.5f, 458.62f)
                quadTo(180f, 467.25f, 180f, 480f)
                quadTo(180f, 492f, 171.38f, 501f)
                quadTo(162.75f, 510f, 150f, 510f)
                close()
                moveTo(150f, 680f)
                quadTo(138f, 680f, 129f, 671f)
                quadTo(120f, 662f, 120f, 649.5f)
                quadTo(120f, 637f, 129f, 628.5f)
                quadTo(138f, 620f, 150.5f, 620f)
                quadTo(163f, 620f, 171.5f, 628.62f)
                quadTo(180f, 637.25f, 180f, 650f)
                quadTo(180f, 662f, 171.38f, 671f)
                quadTo(162.75f, 680f, 150f, 680f)
                close()
            }
        }.build()
        return _List!!
    }

@Suppress("ObjectPropertyName")
private var _List: ImageVector? = null
