package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PrivateConnectivity: ImageVector
    get() {
        if (_PrivateConnectivity != null) {
            return _PrivateConnectivity!!
        }
        _PrivateConnectivity = ImageVector.Builder(
            name = "PrivateConnectivity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(292f, 688f)
                quadTo(213f, 616f, 202f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(202f, 450f)
                quadTo(213f, 344f, 292f, 272f)
                quadTo(371f, 200f, 480f, 200f)
                quadTo(589f, 200f, 668f, 272f)
                quadTo(747f, 344f, 758f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(758f, 510f)
                quadTo(747f, 616f, 668f, 688f)
                quadTo(589f, 760f, 480f, 760f)
                quadTo(371f, 760f, 292f, 688f)
                close()
                moveTo(365f, 615f)
                lineTo(595f, 615f)
                lineTo(595f, 425f)
                lineTo(556f, 425f)
                lineTo(556f, 384f)
                quadTo(556f, 352f, 534f, 328.5f)
                quadTo(512f, 305f, 480f, 305f)
                quadTo(448f, 305f, 426f, 328.5f)
                quadTo(404f, 352f, 404f, 384f)
                lineTo(404f, 425f)
                lineTo(365f, 425f)
                lineTo(365f, 615f)
                close()
                moveTo(480f, 550f)
                quadTo(467f, 550f, 458.5f, 541.5f)
                quadTo(450f, 533f, 450f, 520f)
                quadTo(450f, 507f, 458.5f, 498.5f)
                quadTo(467f, 490f, 480f, 490f)
                quadTo(493f, 490f, 501.5f, 498.5f)
                quadTo(510f, 507f, 510f, 520f)
                quadTo(510f, 533f, 501.5f, 541.5f)
                quadTo(493f, 550f, 480f, 550f)
                close()
                moveTo(434f, 425f)
                lineTo(434f, 384f)
                quadTo(434f, 364f, 447f, 349.5f)
                quadTo(460f, 335f, 480f, 335f)
                quadTo(500f, 335f, 513f, 349.5f)
                quadTo(526f, 364f, 526f, 384f)
                lineTo(526f, 425f)
                lineTo(434f, 425f)
                close()
            }
        }.build()
        return _PrivateConnectivity!!
    }

@Suppress("ObjectPropertyName")
private var _PrivateConnectivity: ImageVector? = null
