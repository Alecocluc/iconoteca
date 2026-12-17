package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileAlert: ImageVector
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
                moveTo(451f, 564f)
                lineTo(511f, 564f)
                lineTo(511f, 296f)
                lineTo(451f, 296f)
                lineTo(451f, 564f)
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
        return _MobileAlert!!
    }

@Suppress("ObjectPropertyName")
private var _MobileAlert: ImageVector? = null
