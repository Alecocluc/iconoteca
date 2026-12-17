package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RotateLeft: ImageVector
    get() {
        if (_RotateLeft != null) {
            return _RotateLeft!!
        }
        _RotateLeft = ImageVector.Builder(
            name = "RotateLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(435f, 880f)
                quadTo(387f, 873f, 342f, 855f)
                quadTo(297f, 837f, 257f, 807f)
                lineTo(300f, 763f)
                quadTo(332f, 787f, 366f, 800.5f)
                quadTo(400f, 814f, 435f, 820f)
                lineTo(435f, 880f)
                close()
                moveTo(525f, 880f)
                lineTo(525f, 820f)
                quadTo(635f, 799f, 707.5f, 716.5f)
                quadTo(780f, 634f, 780f, 517f)
                quadTo(780f, 390f, 693.5f, 303.5f)
                quadTo(607f, 217f, 480f, 217f)
                lineTo(460f, 217f)
                lineTo(539f, 296f)
                lineTo(495f, 340f)
                lineTo(342f, 187f)
                lineTo(495f, 34f)
                lineTo(539f, 78f)
                lineTo(460f, 157f)
                lineTo(480f, 157f)
                quadTo(555f, 157f, 620.5f, 185f)
                quadTo(686f, 213f, 735f, 262f)
                quadTo(784f, 311f, 812f, 376.5f)
                quadTo(840f, 442f, 840f, 517f)
                quadTo(840f, 657f, 751f, 758f)
                quadTo(662f, 859f, 525f, 880f)
                close()
                moveTo(194f, 744f)
                quadTo(166f, 706f, 147.5f, 659.5f)
                quadTo(129f, 613f, 122f, 562f)
                lineTo(183f, 562f)
                quadTo(188f, 600f, 201.5f, 635f)
                quadTo(215f, 670f, 238f, 700f)
                lineTo(194f, 744f)
                close()
                moveTo(122f, 472f)
                quadTo(129f, 422f, 147f, 376.5f)
                quadTo(165f, 331f, 194f, 291f)
                lineTo(238f, 334f)
                quadTo(215f, 367f, 201.5f, 402f)
                quadTo(188f, 437f, 183f, 472f)
                lineTo(122f, 472f)
                close()
            }
        }.build()
        return _RotateLeft!!
    }

@Suppress("ObjectPropertyName")
private var _RotateLeft: ImageVector? = null
