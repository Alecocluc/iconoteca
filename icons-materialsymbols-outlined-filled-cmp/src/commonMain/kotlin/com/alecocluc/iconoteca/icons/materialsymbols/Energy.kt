package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Energy: ImageVector
    get() {
        if (_Energy != null) {
            return _Energy!!
        }
        _Energy = ImageVector.Builder(
            name = "Energy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373f, 880f)
                lineTo(373f, 853f)
                quadTo(373f, 820f, 396.5f, 797.5f)
                quadTo(420f, 775f, 453f, 774f)
                lineTo(453f, 474f)
                quadTo(427f, 468f, 407f, 451f)
                quadTo(387f, 434f, 376f, 410f)
                lineTo(286f, 432f)
                quadTo(255f, 440f, 226.5f, 428.5f)
                quadTo(198f, 417f, 188f, 388f)
                lineTo(366f, 344f)
                quadTo(372f, 301f, 403.5f, 272.5f)
                quadTo(435f, 244f, 478f, 242f)
                lineTo(506f, 144f)
                quadTo(515f, 113f, 539f, 92.5f)
                quadTo(563f, 72f, 592f, 79f)
                lineTo(542f, 258f)
                quadTo(571f, 272f, 586f, 300f)
                quadTo(601f, 328f, 601f, 360f)
                quadTo(601f, 374f, 597.5f, 387.5f)
                quadTo(594f, 401f, 588f, 413f)
                lineTo(650f, 480f)
                quadTo(671f, 503f, 676.5f, 534f)
                quadTo(682f, 565f, 663f, 589f)
                lineTo(542f, 461f)
                quadTo(537f, 467f, 529f, 470f)
                quadTo(521f, 473f, 513f, 474f)
                lineTo(513f, 774f)
                quadTo(546f, 775f, 570f, 797.5f)
                quadTo(594f, 820f, 594f, 853f)
                lineTo(594f, 880f)
                lineTo(373f, 880f)
                close()
                moveTo(531.5f, 408.5f)
                quadTo(551f, 389f, 551f, 360f)
                quadTo(551f, 331f, 531.5f, 311.5f)
                quadTo(512f, 292f, 483f, 292f)
                quadTo(454f, 292f, 434.5f, 311.5f)
                quadTo(415f, 331f, 415f, 360f)
                quadTo(415f, 389f, 434.5f, 408.5f)
                quadTo(454f, 428f, 483f, 428f)
                quadTo(512f, 428f, 531.5f, 408.5f)
                close()
            }
        }.build()
        return _Energy!!
    }

@Suppress("ObjectPropertyName")
private var _Energy: ImageVector? = null
