package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BucketCheck: ImageVector
    get() {
        if (_BucketCheck != null) {
            return _BucketCheck!!
        }
        _BucketCheck = ImageVector.Builder(
            name = "BucketCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 840f)
                quadTo(233.65f, 840f, 214.32f, 823.5f)
                quadTo(195f, 807f, 191f, 781f)
                lineTo(120f, 285f)
                lineTo(243f, 285f)
                lineTo(243f, 180f)
                quadTo(243f, 155.25f, 260.63f, 137.62f)
                quadTo(278.25f, 120f, 303f, 120f)
                lineTo(658f, 120f)
                quadTo(682.75f, 120f, 700.38f, 137.62f)
                quadTo(718f, 155.25f, 718f, 180f)
                lineTo(718f, 285f)
                lineTo(841f, 285f)
                lineTo(770f, 781f)
                quadTo(766f, 807f, 746.5f, 823.5f)
                quadTo(727f, 840f, 701f, 840f)
                lineTo(260f, 840f)
                close()
                moveTo(189f, 345f)
                lineTo(252f, 780f)
                lineTo(710.12f, 780f)
                lineTo(772f, 345f)
                lineTo(189f, 345f)
                close()
                moveTo(437f, 670f)
                lineTo(626f, 482f)
                lineTo(583f, 439f)
                lineTo(437f, 585f)
                lineTo(378f, 527f)
                lineTo(336f, 569f)
                lineTo(437f, 670f)
                close()
                moveTo(303f, 285f)
                lineTo(658f, 285f)
                lineTo(658f, 180f)
                lineTo(303f, 180f)
                lineTo(303f, 285f)
                close()
                moveTo(481f, 562f)
                close()
            }
        }.build()
        return _BucketCheck!!
    }

@Suppress("ObjectPropertyName")
private var _BucketCheck: ImageVector? = null
