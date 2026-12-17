package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BookmarkBag: ImageVector
    get() {
        if (_BookmarkBag != null) {
            return _BookmarkBag!!
        }
        _BookmarkBag = ImageVector.Builder(
            name = "BookmarkBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(441.5f, 601.5f)
                quadTo(450f, 593f, 450f, 580f)
                lineTo(450f, 570f)
                lineTo(510f, 570f)
                lineTo(510f, 580f)
                quadTo(510f, 593f, 518.5f, 601.5f)
                quadTo(527f, 610f, 540f, 610f)
                quadTo(553f, 610f, 561.5f, 601.5f)
                quadTo(570f, 593f, 570f, 580f)
                lineTo(570f, 570f)
                quadTo(587f, 570f, 598.5f, 558.5f)
                quadTo(610f, 547f, 610f, 530f)
                lineTo(610f, 360f)
                quadTo(610f, 343f, 598.5f, 331.5f)
                quadTo(587f, 320f, 570f, 320f)
                lineTo(550f, 320f)
                lineTo(550f, 270f)
                quadTo(550f, 253f, 538.5f, 241.5f)
                quadTo(527f, 230f, 510f, 230f)
                lineTo(450f, 230f)
                quadTo(433f, 230f, 421.5f, 241.5f)
                quadTo(410f, 253f, 410f, 270f)
                lineTo(410f, 320f)
                lineTo(390f, 320f)
                quadTo(373f, 320f, 361.5f, 331.5f)
                quadTo(350f, 343f, 350f, 360f)
                lineTo(350f, 530f)
                quadTo(350f, 547f, 361.5f, 558.5f)
                quadTo(373f, 570f, 390f, 570f)
                lineTo(390f, 580f)
                quadTo(390f, 593f, 398.5f, 601.5f)
                quadTo(407f, 610f, 420f, 610f)
                quadTo(433f, 610f, 441.5f, 601.5f)
                close()
                moveTo(450f, 320f)
                lineTo(450f, 270f)
                lineTo(510f, 270f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                close()
                moveTo(480f, 720f)
                lineTo(284f, 804f)
                quadTo(254f, 817f, 227f, 799.24f)
                quadTo(200f, 781.49f, 200f, 749f)
                lineTo(200f, 175f)
                quadTo(200f, 151f, 218f, 133f)
                quadTo(236f, 115f, 260f, 115f)
                lineTo(700f, 115f)
                quadTo(724f, 115f, 742f, 133f)
                quadTo(760f, 151f, 760f, 175f)
                lineTo(760f, 749f)
                quadTo(760f, 781.49f, 733f, 799.24f)
                quadTo(706f, 817f, 676f, 804f)
                lineTo(480f, 720f)
                close()
                moveTo(480f, 656f)
                lineTo(700f, 749f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                lineTo(260f, 749f)
                lineTo(480f, 656f)
                close()
                moveTo(480f, 175f)
                lineTo(260f, 175f)
                lineTo(700f, 175f)
                lineTo(480f, 175f)
                close()
            }
        }.build()
        return _BookmarkBag!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkBag: ImageVector? = null
