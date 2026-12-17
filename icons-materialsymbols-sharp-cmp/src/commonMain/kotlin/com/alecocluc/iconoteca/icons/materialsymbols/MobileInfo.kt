package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileInfo: ImageVector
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
                moveTo(450f, 662f)
                lineTo(510f, 662f)
                lineTo(510f, 406f)
                lineTo(450f, 406f)
                lineTo(450f, 662f)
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
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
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
            }
        }.build()
        return _MobileInfo!!
    }

@Suppress("ObjectPropertyName")
private var _MobileInfo: ImageVector? = null
