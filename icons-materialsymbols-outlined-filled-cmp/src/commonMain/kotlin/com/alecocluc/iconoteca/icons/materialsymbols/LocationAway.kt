package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocationAway: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 360f)
                lineTo(400f, 120f)
                lineTo(640f, 300f)
                quadTo(566f, 300f, 513f, 352.5f)
                quadTo(460f, 405f, 460f, 480f)
                quadTo(460f, 515f, 472f, 545.5f)
                quadTo(484f, 576f, 506f, 600f)
                quadTo(480f, 608f, 455.5f, 618.5f)
                quadTo(431f, 629f, 408f, 643f)
                quadTo(376f, 661f, 358f, 694f)
                quadTo(340f, 727f, 340f, 764f)
                lineTo(340f, 840f)
                lineTo(80f, 840f)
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
            }
        }.build()
        return _LocationAway!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAway: ImageVector? = null
