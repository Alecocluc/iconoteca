package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileInfo: ImageVector
    get() {
        if (_MobileInfo != null) {
            return _MobileInfo!!
        }
        _MobileInfo = ImageVector.Builder(
            name = "MobileInfo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(501.5f, 653.37f)
                quadTo(510f, 644.75f, 510f, 632f)
                lineTo(510f, 436f)
                quadTo(510f, 423.25f, 501.32f, 414.62f)
                quadTo(492.65f, 406f, 479.82f, 406f)
                quadTo(467f, 406f, 458.5f, 414.62f)
                quadTo(450f, 423.25f, 450f, 436f)
                lineTo(450f, 632f)
                quadTo(450f, 644.75f, 458.68f, 653.37f)
                quadTo(467.35f, 662f, 480.18f, 662f)
                quadTo(493f, 662f, 501.5f, 653.37f)
                close()
                moveTo(503.5f, 352.52f)
                quadTo(513f, 343.04f, 513f, 329.02f)
                quadTo(513f, 315f, 503f, 305.5f)
                quadTo(493f, 296f, 479f, 296f)
                quadTo(465f, 296f, 456f, 305.48f)
                quadTo(447f, 314.96f, 447f, 328.98f)
                quadTo(447f, 343f, 456.48f, 352.5f)
                quadTo(465.96f, 362f, 479.98f, 362f)
                quadTo(494f, 362f, 503.5f, 352.52f)
                close()
            }
        }.build()
        return _MobileInfo!!
    }

@Suppress("ObjectPropertyName")
private var _MobileInfo: ImageVector? = null
