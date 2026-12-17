package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DataLossPrevention: ImageVector
    get() {
        if (_DataLossPrevention != null) {
            return _DataLossPrevention!!
        }
        _DataLossPrevention = ImageVector.Builder(
            name = "DataLossPrevention",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 380f)
                quadTo(459f, 380f, 479.5f, 359.5f)
                quadTo(500f, 339f, 500f, 310f)
                quadTo(500f, 281f, 479.5f, 260.5f)
                quadTo(459f, 240f, 430f, 240f)
                quadTo(401f, 240f, 380.5f, 260.5f)
                quadTo(360f, 281f, 360f, 310f)
                quadTo(360f, 339f, 380.5f, 359.5f)
                quadTo(401f, 380f, 430f, 380f)
                close()
                moveTo(430f, 540f)
                quadTo(469f, 540f, 505f, 524f)
                quadTo(541f, 508f, 568f, 479f)
                quadTo(536f, 459f, 501f, 449.5f)
                quadTo(466f, 440f, 430f, 440f)
                quadTo(394f, 440f, 359f, 449.5f)
                quadTo(324f, 459f, 292f, 479f)
                quadTo(320f, 508f, 356f, 524f)
                quadTo(392f, 540f, 430f, 540f)
                close()
                moveTo(430f, 700f)
                quadTo(301f, 700f, 210.5f, 609.5f)
                quadTo(120f, 519f, 120f, 390f)
                quadTo(120f, 261f, 210.5f, 170.5f)
                quadTo(301f, 80f, 430f, 80f)
                quadTo(559f, 80f, 649.5f, 170.5f)
                quadTo(740f, 261f, 740f, 390f)
                quadTo(740f, 444f, 720.5f, 495.5f)
                quadTo(701f, 547f, 669f, 587f)
                lineTo(859f, 777f)
                quadTo(868f, 786f, 868f, 798f)
                quadTo(868f, 810f, 859f, 819f)
                quadTo(850f, 828f, 838f, 828f)
                quadTo(826f, 828f, 817f, 819f)
                lineTo(627f, 629f)
                quadTo(587f, 661f, 535.5f, 680.5f)
                quadTo(484f, 700f, 430f, 700f)
                close()
            }
        }.build()
        return _DataLossPrevention!!
    }

@Suppress("ObjectPropertyName")
private var _DataLossPrevention: ImageVector? = null
