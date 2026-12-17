package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PermCameraMic: ImageVector
    get() {
        if (_PermCameraMic != null) {
            return _PermCameraMic!!
        }
        _PermCameraMic = ImageVector.Builder(
            name = "PermCameraMic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(386f, 840f)
                lineTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 243f, 98f, 225f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(844f, 207f, 862f, 225f)
                quadTo(880f, 243f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(573f, 840f)
                lineTo(573f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                lineTo(386f, 780f)
                lineTo(386f, 840f)
                close()
                moveTo(449f, 840f)
                lineTo(509f, 840f)
                lineTo(509f, 699f)
                quadTo(594f, 688f, 653.5f, 625f)
                quadTo(713f, 562f, 713f, 474f)
                lineTo(653f, 474f)
                quadTo(653f, 541f, 602.5f, 590.5f)
                quadTo(552f, 640f, 480.16f, 640f)
                quadTo(408.32f, 640f, 357.16f, 590.5f)
                quadTo(306f, 541f, 306f, 474f)
                lineTo(246f, 474f)
                quadTo(246f, 562f, 305f, 625f)
                quadTo(364f, 688f, 449f, 699f)
                lineTo(449f, 840f)
                close()
                moveTo(527.5f, 521.5f)
                quadTo(546f, 503f, 546f, 474f)
                lineTo(546f, 300f)
                quadTo(546f, 271f, 527.5f, 252.5f)
                quadTo(509f, 234f, 480f, 234f)
                quadTo(451f, 234f, 432f, 252.5f)
                quadTo(413f, 271f, 413f, 300f)
                lineTo(413f, 474f)
                quadTo(413f, 503f, 432f, 521.5f)
                quadTo(451f, 540f, 480f, 540f)
                quadTo(509f, 540f, 527.5f, 521.5f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(140f, 780f)
                close()
            }
        }.build()
        return _PermCameraMic!!
    }

@Suppress("ObjectPropertyName")
private var _PermCameraMic: ImageVector? = null
