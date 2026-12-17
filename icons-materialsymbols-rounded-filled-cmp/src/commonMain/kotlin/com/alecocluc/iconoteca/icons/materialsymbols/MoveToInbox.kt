package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoveToInbox: ImageVector
    get() {
        if (_MoveToInbox != null) {
            return _MoveToInbox!!
        }
        _MoveToInbox = ImageVector.Builder(
            name = "MoveToInbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(480f, 667f)
                quadTo(515f, 667f, 544f, 649f)
                quadTo(573f, 631f, 591f, 601f)
                quadTo(597f, 590f, 609f, 587f)
                quadTo(621f, 584f, 633f, 584f)
                lineTo(780f, 584f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 584f)
                lineTo(327f, 584f)
                quadTo(339f, 584f, 351f, 587f)
                quadTo(363f, 590f, 369f, 601f)
                quadTo(387f, 631f, 416f, 649f)
                quadTo(445f, 667f, 480f, 667f)
                close()
                moveTo(450f, 422f)
                lineTo(450f, 263f)
                quadTo(450f, 250f, 458.5f, 241.5f)
                quadTo(467f, 233f, 480f, 233f)
                quadTo(493f, 233f, 501.5f, 241.5f)
                quadTo(510f, 250f, 510f, 263f)
                lineTo(510f, 422f)
                lineTo(569f, 363f)
                quadTo(574f, 358f, 579.5f, 356f)
                quadTo(585f, 354f, 590.5f, 354f)
                quadTo(596f, 354f, 602f, 356f)
                quadTo(608f, 358f, 612f, 363f)
                quadTo(621f, 372f, 621f, 384.5f)
                quadTo(621f, 397f, 612f, 406f)
                lineTo(501f, 517f)
                quadTo(496f, 522f, 491f, 524f)
                quadTo(486f, 526f, 480f, 526f)
                quadTo(474f, 526f, 469f, 524f)
                quadTo(464f, 522f, 459f, 517f)
                lineTo(348f, 406f)
                quadTo(344f, 401f, 341.5f, 395.5f)
                quadTo(339f, 390f, 339.5f, 384.5f)
                quadTo(340f, 379f, 342.5f, 373f)
                quadTo(345f, 367f, 349f, 363f)
                quadTo(358f, 354f, 370.5f, 354f)
                quadTo(383f, 354f, 392f, 363f)
                lineTo(450f, 422f)
                close()
            }
        }.build()
        return _MoveToInbox!!
    }

@Suppress("ObjectPropertyName")
private var _MoveToInbox: ImageVector? = null
