package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FiberSmartRecord: ImageVector
    get() {
        if (_FiberSmartRecord != null) {
            return _FiberSmartRecord!!
        }
        _FiberSmartRecord = ImageVector.Builder(
            name = "FiberSmartRecord",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 760f)
                quadTo(243f, 760f, 161.5f, 678.5f)
                quadTo(80f, 597f, 80f, 480f)
                quadTo(80f, 363f, 161.5f, 281.5f)
                quadTo(243f, 200f, 360f, 200f)
                quadTo(477f, 200f, 558.5f, 281.5f)
                quadTo(640f, 363f, 640f, 480f)
                quadTo(640f, 597f, 558.5f, 678.5f)
                quadTo(477f, 760f, 360f, 760f)
                close()
                moveTo(360f, 480f)
                close()
                moveTo(645f, 753f)
                lineTo(645f, 693f)
                quadTo(723f, 679f, 771.5f, 617.5f)
                quadTo(820f, 556f, 820f, 477f)
                quadTo(820f, 398f, 771f, 337f)
                quadTo(722f, 276f, 645f, 262f)
                lineTo(645f, 202f)
                quadTo(747f, 218f, 813.5f, 296f)
                quadTo(880f, 374f, 880f, 477f)
                quadTo(880f, 580f, 813.5f, 658f)
                quadTo(747f, 736f, 645f, 753f)
                close()
                moveTo(516f, 636f)
                quadTo(580f, 572f, 580f, 480f)
                quadTo(580f, 388f, 516f, 324f)
                quadTo(452f, 260f, 360f, 260f)
                quadTo(268f, 260f, 204f, 324f)
                quadTo(140f, 388f, 140f, 480f)
                quadTo(140f, 572f, 204f, 636f)
                quadTo(268f, 700f, 360f, 700f)
                quadTo(452f, 700f, 516f, 636f)
                close()
            }
        }.build()
        return _FiberSmartRecord!!
    }

@Suppress("ObjectPropertyName")
private var _FiberSmartRecord: ImageVector? = null
