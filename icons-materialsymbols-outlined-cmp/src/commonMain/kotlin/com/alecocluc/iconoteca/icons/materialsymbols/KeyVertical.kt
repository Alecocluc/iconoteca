package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.KeyVertical: ImageVector
    get() {
        if (_KeyVertical != null) {
            return _KeyVertical!!
        }
        _KeyVertical = ImageVector.Builder(
            name = "KeyVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 232f)
                quadTo(472f, 212f, 500f, 212f)
                quadTo(528f, 212f, 548f, 232f)
                quadTo(568f, 252f, 568f, 280f)
                quadTo(568f, 308f, 548f, 328f)
                quadTo(528f, 348f, 500f, 348f)
                quadTo(472f, 348f, 452f, 328f)
                quadTo(432f, 308f, 432f, 280f)
                quadTo(432f, 252f, 452f, 232f)
                close()
                moveTo(490f, 960f)
                lineTo(337f, 793f)
                lineTo(401f, 705f)
                lineTo(337f, 617f)
                lineTo(397f, 542f)
                lineTo(397f, 497f)
                quadTo(337f, 465f, 298.5f, 412f)
                quadTo(260f, 359f, 260f, 280f)
                quadTo(260f, 180f, 330f, 110f)
                quadTo(400f, 40f, 500f, 40f)
                quadTo(600f, 40f, 670f, 110f)
                quadTo(740f, 180f, 740f, 280f)
                quadTo(740f, 352f, 706f, 404.5f)
                quadTo(672f, 457f, 603f, 497f)
                lineTo(603f, 847f)
                lineTo(490f, 960f)
                close()
                moveTo(320f, 280f)
                quadTo(320f, 338f, 358.5f, 390f)
                quadTo(397f, 442f, 457f, 456f)
                lineTo(457f, 564f)
                lineTo(412f, 618f)
                lineTo(475f, 706f)
                lineTo(413f, 788f)
                lineTo(492f, 873f)
                lineTo(543f, 822f)
                lineTo(543f, 456f)
                quadTo(609f, 437f, 644.5f, 389.5f)
                quadTo(680f, 342f, 680f, 280f)
                quadTo(680f, 205f, 627.5f, 152.5f)
                quadTo(575f, 100f, 500f, 100f)
                quadTo(425f, 100f, 372.5f, 152.5f)
                quadTo(320f, 205f, 320f, 280f)
                close()
            }
        }.build()
        return _KeyVertical!!
    }

@Suppress("ObjectPropertyName")
private var _KeyVertical: ImageVector? = null
