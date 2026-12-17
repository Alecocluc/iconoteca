package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DevicesFold2: ImageVector
    get() {
        if (_DevicesFold2 != null) {
            return _DevicesFold2!!
        }
        _DevicesFold2 = ImageVector.Builder(
            name = "DevicesFold2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(696f, 840f)
                lineTo(260f, 840f)
                quadTo(235.25f, 840f, 217.63f, 822.37f)
                quadTo(200f, 804.75f, 200f, 780f)
                lineTo(200f, 180f)
                quadTo(200f, 155.25f, 217.63f, 137.62f)
                quadTo(235.25f, 120f, 260f, 120f)
                lineTo(717f, 120f)
                quadTo(735.85f, 120f, 750.92f, 130.5f)
                quadTo(766f, 141f, 773f, 158f)
                lineTo(881f, 428f)
                quadTo(893f, 457f, 875.51f, 483.5f)
                quadTo(858.01f, 510f, 826f, 510f)
                lineTo(756f, 510f)
                lineTo(756f, 780f)
                quadTo(756f, 804.75f, 738.38f, 822.37f)
                quadTo(720.75f, 840f, 696f, 840f)
                close()
                moveTo(826f, 450f)
                lineTo(717f, 180f)
                lineTo(255f, 180f)
                lineTo(363f, 450f)
                lineTo(826f, 450f)
                close()
                moveTo(696f, 780f)
                lineTo(696f, 510f)
                lineTo(364f, 510f)
                quadTo(345.15f, 510f, 330.08f, 499.5f)
                quadTo(315f, 489f, 308f, 472f)
                lineTo(260f, 353f)
                lineTo(260f, 780f)
                lineTo(696f, 780f)
                close()
                moveTo(541f, 315f)
                close()
            }
        }.build()
        return _DevicesFold2!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesFold2: ImageVector? = null
