package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkCheck: ImageVector
    get() {
        if (_NetworkCheck != null) {
            return _NetworkCheck!!
        }
        _NetworkCheck = ImageVector.Builder(
            name = "NetworkCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(63f, 423f)
                lineTo(0f, 360f)
                quadTo(95f, 263f, 219.5f, 211.5f)
                quadTo(344f, 160f, 480f, 160f)
                quadTo(509f, 160f, 537.5f, 162.5f)
                quadTo(566f, 165f, 595f, 169f)
                lineTo(553f, 254f)
                quadTo(535f, 251f, 516.5f, 250.5f)
                quadTo(498f, 250f, 480f, 250f)
                quadTo(362f, 250f, 255f, 295.5f)
                quadTo(148f, 341f, 63f, 423f)
                close()
                moveTo(187f, 542f)
                lineTo(123f, 478f)
                quadTo(204f, 410f, 303f, 377f)
                quadTo(402f, 344f, 508f, 349f)
                lineTo(466f, 439f)
                quadTo(389f, 437f, 318f, 465f)
                quadTo(247f, 493f, 187f, 542f)
                close()
                moveTo(444f, 796f)
                quadTo(415f, 785f, 403.5f, 755f)
                quadTo(392f, 725f, 406f, 696f)
                lineTo(643f, 206f)
                quadTo(646f, 198f, 653.5f, 195.5f)
                quadTo(661f, 193f, 669f, 195f)
                quadTo(677f, 197f, 682f, 204f)
                quadTo(687f, 211f, 685f, 219f)
                lineTo(547f, 754f)
                quadTo(539f, 786f, 507.5f, 797.5f)
                quadTo(476f, 809f, 444f, 796f)
                close()
                moveTo(774f, 543f)
                quadTo(752f, 524f, 728f, 508.5f)
                quadTo(704f, 493f, 678f, 482f)
                lineTo(701f, 394f)
                quadTo(739f, 409f, 773f, 430f)
                quadTo(807f, 451f, 837f, 478f)
                lineTo(774f, 543f)
                close()
                moveTo(897f, 423f)
                quadTo(859f, 386f, 816f, 355.5f)
                quadTo(773f, 325f, 724f, 304f)
                lineTo(746f, 214f)
                quadTo(806f, 240f, 859.5f, 277f)
                quadTo(913f, 314f, 960f, 360f)
                lineTo(897f, 423f)
                close()
            }
        }.build()
        return _NetworkCheck!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkCheck: ImageVector? = null
