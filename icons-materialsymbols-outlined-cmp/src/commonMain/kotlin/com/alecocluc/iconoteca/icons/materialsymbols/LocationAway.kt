package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocationAway: ImageVector
    get() {
        if (_LocationAway != null) {
            return _LocationAway!!
        }
        _LocationAway = ImageVector.Builder(
            name = "LocationAway",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 487f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 360f)
                lineTo(400f, 120f)
                lineTo(640f, 300f)
                quadTo(620f, 300f, 600f, 304.5f)
                quadTo(580f, 309f, 563f, 317f)
                lineTo(400f, 195f)
                lineTo(140f, 390f)
                lineTo(140f, 780f)
                lineTo(340f, 780f)
                lineTo(340f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(400f, 840f)
                lineTo(400f, 764f)
                quadTo(400f, 743f, 410.5f, 724.5f)
                quadTo(421f, 706f, 439f, 695f)
                quadTo(485f, 668f, 535.5f, 654f)
                quadTo(586f, 640f, 640f, 640f)
                quadTo(694f, 640f, 744.5f, 654f)
                quadTo(795f, 668f, 841f, 695f)
                quadTo(859f, 706f, 869.5f, 724.5f)
                quadTo(880f, 743f, 880f, 764f)
                lineTo(880f, 840f)
                lineTo(400f, 840f)
                close()
                moveTo(460f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 751f)
                quadTo(778f, 727f, 732.77f, 713.5f)
                quadTo(687.55f, 700f, 640f, 700f)
                quadTo(592.45f, 700f, 547.23f, 714f)
                quadTo(502f, 728f, 460f, 752f)
                lineTo(460f, 780f)
                close()
                moveTo(555f, 565f)
                quadTo(520f, 530f, 520f, 480f)
                quadTo(520f, 430f, 555f, 395f)
                quadTo(590f, 360f, 640f, 360f)
                quadTo(690f, 360f, 725f, 395f)
                quadTo(760f, 430f, 760f, 480f)
                quadTo(760f, 530f, 725f, 565f)
                quadTo(690f, 600f, 640f, 600f)
                quadTo(590f, 600f, 555f, 565f)
                close()
                moveTo(682.5f, 522.5f)
                quadTo(700f, 505f, 700f, 480f)
                quadTo(700f, 455f, 682.5f, 437.5f)
                quadTo(665f, 420f, 640f, 420f)
                quadTo(615f, 420f, 597.5f, 437.5f)
                quadTo(580f, 455f, 580f, 480f)
                quadTo(580f, 505f, 597.5f, 522.5f)
                quadTo(615f, 540f, 640f, 540f)
                quadTo(665f, 540f, 682.5f, 522.5f)
                close()
                moveTo(640f, 780f)
                close()
            }
        }.build()
        return _LocationAway!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAway: ImageVector? = null
