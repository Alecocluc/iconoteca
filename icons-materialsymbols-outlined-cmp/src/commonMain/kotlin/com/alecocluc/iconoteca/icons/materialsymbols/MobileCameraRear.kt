package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileCameraRear: ImageVector
    get() {
        if (_MobileCameraRear != null) {
            return _MobileCameraRear!!
        }
        _MobileCameraRear = ImageVector.Builder(
            name = "MobileCameraRear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(401f, 900f)
                lineTo(358f, 857f)
                lineTo(415f, 800f)
                lineTo(200f, 800f)
                lineTo(200f, 740f)
                lineTo(417f, 740f)
                lineTo(358f, 681f)
                lineTo(401f, 638f)
                lineTo(532f, 769f)
                lineTo(401f, 900f)
                close()
                moveTo(560f, 800f)
                lineTo(560f, 740f)
                lineTo(760f, 740f)
                lineTo(760f, 800f)
                lineTo(560f, 800f)
                close()
                moveTo(480f, 414f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 688f)
                lineTo(200f, 688f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(700f, 80f)
                quadTo(724f, 80f, 742f, 98f)
                quadTo(760f, 116f, 760f, 140f)
                lineTo(760f, 290f)
                quadTo(778f, 293f, 790f, 306.95f)
                quadTo(802f, 320.91f, 802f, 338.58f)
                lineTo(802f, 413f)
                quadTo(802f, 432f, 790f, 446f)
                quadTo(778f, 460f, 760f, 463f)
                lineTo(760f, 688f)
                lineTo(700f, 688f)
                lineTo(700f, 140f)
                lineTo(260f, 140f)
                close()
                moveTo(500f, 271f)
                quadTo(509f, 262f, 509f, 250f)
                quadTo(509f, 238f, 500f, 229f)
                quadTo(491f, 220f, 479f, 220f)
                quadTo(467f, 220f, 458f, 229f)
                quadTo(449f, 238f, 449f, 250f)
                quadTo(449f, 262f, 458f, 271f)
                quadTo(467f, 280f, 479f, 280f)
                quadTo(491f, 280f, 500f, 271f)
                close()
            }
        }.build()
        return _MobileCameraRear!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCameraRear: ImageVector? = null
