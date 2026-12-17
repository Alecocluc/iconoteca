package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MicOff: ImageVector
    get() {
        if (_MicOff != null) {
            return _MicOff!!
        }
        _MicOff = ImageVector.Builder(
            name = "MicOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(686f, 599f)
                lineTo(643f, 556f)
                quadTo(664f, 530f, 674f, 497.5f)
                quadTo(684f, 465f, 684f, 431f)
                lineTo(744f, 431f)
                quadTo(744f, 477f, 729f, 520f)
                quadTo(714f, 563f, 686f, 599f)
                close()
                moveTo(461f, 374f)
                close()
                moveTo(558f, 471f)
                lineTo(505f, 419f)
                lineTo(505f, 181f)
                quadTo(505f, 164f, 493f, 152f)
                quadTo(481f, 140f, 464f, 140f)
                quadTo(447f, 140f, 435f, 152f)
                quadTo(423f, 164f, 423f, 181f)
                lineTo(423f, 336f)
                lineTo(363f, 276f)
                lineTo(363f, 181f)
                quadTo(363f, 139f, 392.5f, 109.5f)
                quadTo(422f, 80f, 464f, 80f)
                quadTo(506f, 80f, 535.5f, 109.5f)
                quadTo(565f, 139f, 565f, 181f)
                lineTo(565f, 431f)
                quadTo(565f, 439f, 563.5f, 451f)
                quadTo(562f, 463f, 558f, 471f)
                close()
                moveTo(434f, 840f)
                lineTo(434f, 704f)
                quadTo(328f, 693f, 256f, 615f)
                quadTo(184f, 537f, 184f, 431f)
                lineTo(244f, 431f)
                quadTo(244f, 522f, 308.5f, 584f)
                quadTo(373f, 646f, 464f, 646f)
                quadTo(502f, 646f, 537f, 633.5f)
                quadTo(572f, 621f, 601f, 599f)
                lineTo(644f, 642f)
                quadTo(613f, 668f, 575f, 683.5f)
                quadTo(537f, 699f, 494f, 704f)
                lineTo(494f, 840f)
                lineTo(434f, 840f)
                close()
                moveTo(831f, 905f)
                lineTo(36f, 110f)
                lineTo(74f, 72f)
                lineTo(869f, 867f)
                lineTo(831f, 905f)
                close()
            }
        }.build()
        return _MicOff!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff: ImageVector? = null
