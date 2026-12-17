package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Dataset: ImageVector
    get() {
        if (_Dataset != null) {
            return _Dataset!!
        }
        _Dataset = ImageVector.Builder(
            name = "Dataset",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 670f)
                lineTo(400f, 670f)
                quadTo(412f, 670f, 421f, 661f)
                quadTo(430f, 652f, 430f, 640f)
                lineTo(430f, 560f)
                quadTo(430f, 548f, 421f, 539f)
                quadTo(412f, 530f, 400f, 530f)
                lineTo(320f, 530f)
                quadTo(308f, 530f, 299f, 539f)
                quadTo(290f, 548f, 290f, 560f)
                lineTo(290f, 640f)
                quadTo(290f, 652f, 299f, 661f)
                quadTo(308f, 670f, 320f, 670f)
                close()
                moveTo(560f, 670f)
                lineTo(640f, 670f)
                quadTo(652f, 670f, 661f, 661f)
                quadTo(670f, 652f, 670f, 640f)
                lineTo(670f, 560f)
                quadTo(670f, 548f, 661f, 539f)
                quadTo(652f, 530f, 640f, 530f)
                lineTo(560f, 530f)
                quadTo(548f, 530f, 539f, 539f)
                quadTo(530f, 548f, 530f, 560f)
                lineTo(530f, 640f)
                quadTo(530f, 652f, 539f, 661f)
                quadTo(548f, 670f, 560f, 670f)
                close()
                moveTo(320f, 430f)
                lineTo(400f, 430f)
                quadTo(413f, 430f, 421.5f, 421.5f)
                quadTo(430f, 413f, 430f, 400f)
                lineTo(430f, 320f)
                quadTo(430f, 307f, 421.5f, 298.5f)
                quadTo(413f, 290f, 400f, 290f)
                lineTo(320f, 290f)
                quadTo(307f, 290f, 298.5f, 298.5f)
                quadTo(290f, 307f, 290f, 320f)
                lineTo(290f, 400f)
                quadTo(290f, 413f, 298.5f, 421.5f)
                quadTo(307f, 430f, 320f, 430f)
                close()
                moveTo(560f, 430f)
                lineTo(640f, 430f)
                quadTo(653f, 430f, 661.5f, 421.5f)
                quadTo(670f, 413f, 670f, 400f)
                lineTo(670f, 320f)
                quadTo(670f, 307f, 661.5f, 298.5f)
                quadTo(653f, 290f, 640f, 290f)
                lineTo(560f, 290f)
                quadTo(547f, 290f, 538.5f, 298.5f)
                quadTo(530f, 307f, 530f, 320f)
                lineTo(530f, 400f)
                quadTo(530f, 413f, 538.5f, 421.5f)
                quadTo(547f, 430f, 560f, 430f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _Dataset!!
    }

@Suppress("ObjectPropertyName")
private var _Dataset: ImageVector? = null
