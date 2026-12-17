package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileAlert: ImageVector
    get() {
        if (_MobileAlert != null) {
            return _MobileAlert!!
        }
        _MobileAlert = ImageVector.Builder(
            name = "MobileAlert",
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
                moveTo(503.5f, 664.52f)
                quadTo(513f, 655.04f, 513f, 641.02f)
                quadTo(513f, 627f, 503.52f, 617.5f)
                quadTo(494.04f, 608f, 480.02f, 608f)
                quadTo(466f, 608f, 456.5f, 617.48f)
                quadTo(447f, 626.96f, 447f, 640.98f)
                quadTo(447f, 655f, 456.48f, 664.5f)
                quadTo(465.96f, 674f, 479.98f, 674f)
                quadTo(494f, 674f, 503.5f, 664.52f)
                close()
                moveTo(502.5f, 555.37f)
                quadTo(511f, 546.75f, 511f, 534f)
                lineTo(511f, 326f)
                quadTo(511f, 313.25f, 502.32f, 304.62f)
                quadTo(493.65f, 296f, 480.82f, 296f)
                quadTo(468f, 296f, 459.5f, 304.62f)
                quadTo(451f, 313.25f, 451f, 326f)
                lineTo(451f, 534f)
                quadTo(451f, 546.75f, 459.68f, 555.37f)
                quadTo(468.35f, 564f, 481.18f, 564f)
                quadTo(494f, 564f, 502.5f, 555.37f)
                close()
            }
        }.build()
        return _MobileAlert!!
    }

@Suppress("ObjectPropertyName")
private var _MobileAlert: ImageVector? = null
