package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Markdown: ImageVector
    get() {
        if (_Markdown != null) {
            return _Markdown!!
        }
        _Markdown = ImageVector.Builder(
            name = "Markdown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 600f)
                lineTo(760f, 480f)
                lineTo(718f, 437f)
                lineTo(670f, 485f)
                lineTo(670f, 360f)
                lineTo(610f, 360f)
                lineTo(610f, 485f)
                lineTo(562f, 437f)
                lineTo(520f, 480f)
                lineTo(640f, 600f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(219f, 600f)
                lineTo(269f, 600f)
                lineTo(269f, 410f)
                lineTo(322f, 410f)
                lineTo(322f, 537f)
                lineTo(372f, 537f)
                lineTo(372f, 410f)
                lineTo(432f, 410f)
                lineTo(432f, 600f)
                lineTo(482f, 600f)
                lineTo(482f, 400f)
                quadTo(482f, 386f, 469f, 373f)
                quadTo(456f, 360f, 442f, 360f)
                lineTo(259f, 360f)
                quadTo(245f, 360f, 232f, 373f)
                quadTo(219f, 386f, 219f, 400f)
                lineTo(219f, 600f)
                close()
            }
        }.build()
        return _Markdown!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown: ImageVector? = null
