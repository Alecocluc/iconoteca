package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.QueuePlayNext: ImageVector
    get() {
        if (_QueuePlayNext != null) {
            return _QueuePlayNext!!
        }
        _QueuePlayNext = ImageVector.Builder(
            name = "QueuePlayNext",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(791f, 900f)
                lineTo(744f, 854f)
                lineTo(868f, 730f)
                lineTo(745f, 607f)
                lineTo(791f, 561f)
                lineTo(961f, 730f)
                lineTo(791f, 900f)
                close()
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 477f)
                lineTo(820f, 477f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(686f, 700f)
                lineTo(686f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(449f, 591f)
                lineTo(509f, 591f)
                lineTo(509f, 461f)
                lineTo(639f, 461f)
                lineTo(639f, 401f)
                lineTo(509f, 401f)
                lineTo(509f, 271f)
                lineTo(449f, 271f)
                lineTo(449f, 401f)
                lineTo(319f, 401f)
                lineTo(319f, 461f)
                lineTo(449f, 461f)
                lineTo(449f, 591f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _QueuePlayNext!!
    }

@Suppress("ObjectPropertyName")
private var _QueuePlayNext: ImageVector? = null
