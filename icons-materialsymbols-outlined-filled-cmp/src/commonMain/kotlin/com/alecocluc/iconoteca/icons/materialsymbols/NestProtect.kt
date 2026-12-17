package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestProtect: ImageVector
    get() {
        if (_NestProtect != null) {
            return _NestProtect!!
        }
        _NestProtect = ImageVector.Builder(
            name = "NestProtect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(315f, 840f)
                quadTo(234f, 840f, 177f, 783f)
                quadTo(120f, 726f, 120f, 645f)
                lineTo(120f, 315f)
                quadTo(120f, 233.1f, 177f, 176.55f)
                quadTo(234f, 120f, 315f, 120f)
                lineTo(645f, 120f)
                quadTo(726.9f, 120f, 783.45f, 176.55f)
                quadTo(840f, 233.1f, 840f, 315f)
                lineTo(840f, 645f)
                quadTo(840f, 726f, 783.45f, 783f)
                quadTo(726.9f, 840f, 645f, 840f)
                lineTo(315f, 840f)
                close()
                moveTo(315f, 780f)
                lineTo(645f, 780f)
                quadTo(702.38f, 780f, 741.19f, 741.19f)
                quadTo(780f, 702.37f, 780f, 645f)
                lineTo(780f, 315f)
                quadTo(780f, 257.62f, 741.19f, 218.81f)
                quadTo(702.38f, 180f, 645f, 180f)
                lineTo(315f, 180f)
                quadTo(257.63f, 180f, 218.81f, 218.81f)
                quadTo(180f, 257.62f, 180f, 315f)
                lineTo(180f, 645f)
                quadTo(180f, 702.37f, 218.81f, 741.19f)
                quadTo(257.63f, 780f, 315f, 780f)
                close()
                moveTo(480f, 675f)
                quadTo(399f, 675f, 342f, 618f)
                quadTo(285f, 561f, 285f, 479.5f)
                quadTo(285f, 398f, 342f, 341.5f)
                quadTo(399f, 285f, 480.5f, 285f)
                quadTo(562f, 285f, 618.5f, 341.55f)
                quadTo(675f, 398.1f, 675f, 480f)
                quadTo(675f, 561f, 618.45f, 618f)
                quadTo(561.9f, 675f, 480f, 675f)
                close()
                moveTo(480f, 615f)
                quadTo(537.38f, 615f, 576.19f, 576.19f)
                quadTo(615f, 537.37f, 615f, 480f)
                quadTo(615f, 422.62f, 576.19f, 383.81f)
                quadTo(537.38f, 345f, 480f, 345f)
                quadTo(422.63f, 345f, 383.81f, 383.81f)
                quadTo(345f, 422.62f, 345f, 480f)
                quadTo(345f, 537.37f, 383.81f, 576.19f)
                quadTo(422.63f, 615f, 480f, 615f)
                close()
            }
        }.build()
        return _NestProtect!!
    }

@Suppress("ObjectPropertyName")
private var _NestProtect: ImageVector? = null
