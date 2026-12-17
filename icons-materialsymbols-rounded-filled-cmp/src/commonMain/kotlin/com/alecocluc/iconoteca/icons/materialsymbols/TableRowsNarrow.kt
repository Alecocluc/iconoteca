package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TableRowsNarrow: ImageVector
    get() {
        if (_TableRowsNarrow != null) {
            return _TableRowsNarrow!!
        }
        _TableRowsNarrow = ImageVector.Builder(
            name = "TableRowsNarrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 645f)
                quadTo(138f, 645f, 129f, 636f)
                quadTo(120f, 627f, 120f, 615f)
                lineTo(120f, 540f)
                quadTo(120f, 528f, 129f, 519f)
                quadTo(138f, 510f, 150f, 510f)
                lineTo(810f, 510f)
                quadTo(822f, 510f, 831f, 519f)
                quadTo(840f, 528f, 840f, 540f)
                lineTo(840f, 615f)
                quadTo(840f, 627f, 831f, 636f)
                quadTo(822f, 645f, 810f, 645f)
                lineTo(150f, 645f)
                close()
                moveTo(150f, 450f)
                quadTo(138f, 450f, 129f, 441f)
                quadTo(120f, 432f, 120f, 420f)
                lineTo(120f, 345f)
                quadTo(120f, 333f, 129f, 324f)
                quadTo(138f, 315f, 150f, 315f)
                lineTo(810f, 315f)
                quadTo(822f, 315f, 831f, 324f)
                quadTo(840f, 333f, 840f, 345f)
                lineTo(840f, 420f)
                quadTo(840f, 432f, 831f, 441f)
                quadTo(822f, 450f, 810f, 450f)
                lineTo(150f, 450f)
                close()
                moveTo(150f, 255f)
                quadTo(138f, 255f, 129f, 246f)
                quadTo(120f, 237f, 120f, 225f)
                lineTo(120f, 150f)
                quadTo(120f, 138f, 129f, 129f)
                quadTo(138f, 120f, 150f, 120f)
                lineTo(810f, 120f)
                quadTo(822f, 120f, 831f, 129f)
                quadTo(840f, 138f, 840f, 150f)
                lineTo(840f, 225f)
                quadTo(840f, 237f, 831f, 246f)
                quadTo(822f, 255f, 810f, 255f)
                lineTo(150f, 255f)
                close()
                moveTo(150f, 840f)
                quadTo(138f, 840f, 129f, 831f)
                quadTo(120f, 822f, 120f, 810f)
                lineTo(120f, 735f)
                quadTo(120f, 723f, 129f, 714f)
                quadTo(138f, 705f, 150f, 705f)
                lineTo(810f, 705f)
                quadTo(822f, 705f, 831f, 714f)
                quadTo(840f, 723f, 840f, 735f)
                lineTo(840f, 810f)
                quadTo(840f, 822f, 831f, 831f)
                quadTo(822f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
            }
        }.build()
        return _TableRowsNarrow!!
    }

@Suppress("ObjectPropertyName")
private var _TableRowsNarrow: ImageVector? = null
