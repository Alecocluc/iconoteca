package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TableEdit: ImageVector
    get() {
        if (_TableEdit != null) {
            return _TableEdit!!
        }
        _TableEdit = ImageVector.Builder(
            name = "TableEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 530f)
                lineTo(450f, 530f)
                lineTo(450f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 530f)
                close()
                moveTo(180f, 280f)
                lineTo(780f, 280f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 280f)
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
                lineTo(840f, 459f)
                quadTo(826f, 451f, 811f, 447f)
                quadTo(796f, 443f, 780f, 444f)
                quadTo(759f, 445f, 739f, 452.5f)
                quadTo(719f, 460f, 702f, 477f)
                lineTo(649f, 530f)
                lineTo(450f, 727.62f)
                lineTo(450f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 590f)
                lineTo(180f, 590f)
                lineTo(180f, 780f)
                close()
                moveTo(510f, 530f)
                lineTo(649f, 530f)
                lineTo(702f, 477f)
                quadTo(719f, 460f, 739f, 452.5f)
                quadTo(759f, 445f, 780f, 444f)
                lineTo(780f, 340f)
                lineTo(510f, 340f)
                lineTo(510f, 530f)
                close()
                moveTo(520f, 880f)
                lineTo(520f, 757f)
                lineTo(741f, 537f)
                quadTo(750f, 528f, 761f, 524f)
                quadTo(772f, 520f, 783f, 520f)
                quadTo(795f, 520f, 806f, 524.5f)
                quadTo(817f, 529f, 826f, 538f)
                lineTo(863f, 575f)
                quadTo(872f, 584f, 876f, 595f)
                quadTo(880f, 606f, 880f, 617f)
                quadTo(880f, 628f, 875.5f, 639.5f)
                quadTo(871f, 651f, 862.09f, 660f)
                lineTo(643f, 880f)
                lineTo(520f, 880f)
                close()
                moveTo(820f, 617f)
                lineTo(783f, 580f)
                lineTo(820f, 617f)
                close()
                moveTo(580f, 820f)
                lineTo(618f, 820f)
                lineTo(739f, 698f)
                lineTo(702f, 661f)
                lineTo(580f, 782f)
                lineTo(580f, 820f)
                close()
                moveTo(721f, 679f)
                lineTo(702f, 661f)
                lineTo(739f, 698f)
                lineTo(721f, 679f)
                close()
            }
        }.build()
        return _TableEdit!!
    }

@Suppress("ObjectPropertyName")
private var _TableEdit: ImageVector? = null
