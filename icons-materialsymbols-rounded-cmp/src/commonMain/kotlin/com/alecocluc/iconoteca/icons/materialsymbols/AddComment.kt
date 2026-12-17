package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddComment: ImageVector
    get() {
        if (_AddComment != null) {
            return _AddComment!!
        }
        _AddComment = ImageVector.Builder(
            name = "AddComment",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 430f)
                lineTo(450f, 530f)
                quadTo(450f, 542.75f, 458.68f, 551.37f)
                quadTo(467.35f, 560f, 480.18f, 560f)
                quadTo(493f, 560f, 501.5f, 551.37f)
                quadTo(510f, 542.75f, 510f, 530f)
                lineTo(510f, 430f)
                lineTo(610f, 430f)
                quadTo(622.75f, 430f, 631.38f, 421.32f)
                quadTo(640f, 412.65f, 640f, 399.82f)
                quadTo(640f, 387f, 631.38f, 378.5f)
                quadTo(622.75f, 370f, 610f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 270f)
                quadTo(510f, 257.25f, 501.32f, 248.62f)
                quadTo(492.65f, 240f, 479.82f, 240f)
                quadTo(467f, 240f, 458.5f, 248.62f)
                quadTo(450f, 257.25f, 450f, 270f)
                lineTo(450f, 370f)
                lineTo(350f, 370f)
                quadTo(337.25f, 370f, 328.63f, 378.68f)
                quadTo(320f, 387.35f, 320f, 400.18f)
                quadTo(320f, 413f, 328.63f, 421.5f)
                quadTo(337.25f, 430f, 350f, 430f)
                lineTo(450f, 430f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _AddComment!!
    }

@Suppress("ObjectPropertyName")
private var _AddComment: ImageVector? = null
