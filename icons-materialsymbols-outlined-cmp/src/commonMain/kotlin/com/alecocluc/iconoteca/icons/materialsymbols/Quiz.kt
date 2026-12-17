package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Quiz: ImageVector
    get() {
        if (_Quiz != null) {
            return _Quiz!!
        }
        _Quiz = ImageVector.Builder(
            name = "Quiz",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(572f, 608f)
                quadTo(584f, 596f, 584f, 579f)
                quadTo(584f, 562f, 572f, 550f)
                quadTo(560f, 538f, 543f, 538f)
                quadTo(526f, 538f, 514f, 550f)
                quadTo(502f, 562f, 502f, 579f)
                quadTo(502f, 596f, 514f, 608f)
                quadTo(526f, 620f, 543f, 620f)
                quadTo(560f, 620f, 572f, 608f)
                close()
                moveTo(518f, 494f)
                lineTo(565f, 494f)
                quadTo(567f, 465f, 573.5f, 451f)
                quadTo(580f, 437f, 606f, 412f)
                quadTo(633f, 386f, 643.5f, 366.6f)
                quadTo(654f, 347.21f, 654f, 321f)
                quadTo(654f, 275.12f, 622.5f, 246.06f)
                quadTo(591f, 217f, 540f, 217f)
                quadTo(502f, 217f, 472f, 237.5f)
                quadTo(442f, 258f, 428f, 295f)
                lineTo(473f, 314f)
                quadTo(484f, 289f, 500.5f, 276f)
                quadTo(517f, 263f, 540f, 263f)
                quadTo(569.78f, 263f, 588.39f, 280f)
                quadTo(607f, 297f, 607f, 323f)
                quadTo(607f, 343f, 598f, 358f)
                quadTo(589f, 373f, 566f, 390f)
                quadTo(534f, 419f, 526f, 436.5f)
                quadTo(518f, 454f, 518f, 494f)
                close()
                moveTo(260f, 760f)
                quadTo(236f, 760f, 218f, 742f)
                quadTo(200f, 724f, 200f, 700f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 700f)
                lineTo(260f, 140f)
                close()
            }
        }.build()
        return _Quiz!!
    }

@Suppress("ObjectPropertyName")
private var _Quiz: ImageVector? = null
