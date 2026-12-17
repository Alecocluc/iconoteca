package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RotateRight: ImageVector
    get() {
        if (_RotateRight != null) {
            return _RotateRight!!
        }
        _RotateRight = ImageVector.Builder(
            name = "RotateRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(527f, 880f)
                lineTo(527f, 820f)
                quadTo(562f, 814f, 596f, 800.5f)
                quadTo(630f, 787f, 662f, 763f)
                lineTo(705f, 807f)
                quadTo(665f, 837f, 620f, 855f)
                quadTo(575f, 873f, 527f, 880f)
                close()
                moveTo(437f, 880f)
                quadTo(300f, 859f, 211f, 758f)
                quadTo(122f, 657f, 122f, 517f)
                quadTo(122f, 442f, 150f, 376.5f)
                quadTo(178f, 311f, 227f, 262f)
                quadTo(276f, 213f, 341.5f, 185f)
                quadTo(407f, 157f, 482f, 157f)
                lineTo(502f, 157f)
                lineTo(423f, 78f)
                lineTo(467f, 34f)
                lineTo(620f, 187f)
                lineTo(467f, 340f)
                lineTo(423f, 296f)
                lineTo(502f, 217f)
                lineTo(482f, 217f)
                quadTo(355f, 217f, 268.5f, 303.5f)
                quadTo(182f, 390f, 182f, 517f)
                quadTo(182f, 634f, 254.5f, 716.5f)
                quadTo(327f, 799f, 437f, 820f)
                lineTo(437f, 880f)
                close()
                moveTo(768f, 744f)
                lineTo(724f, 700f)
                quadTo(747f, 670f, 760.5f, 635f)
                quadTo(774f, 600f, 779f, 562f)
                lineTo(840f, 562f)
                quadTo(833f, 613f, 814.5f, 659.5f)
                quadTo(796f, 706f, 768f, 744f)
                close()
                moveTo(840f, 472f)
                lineTo(779f, 472f)
                quadTo(774f, 437f, 760.5f, 402f)
                quadTo(747f, 367f, 724f, 334f)
                lineTo(768f, 291f)
                quadTo(797f, 331f, 815f, 376.5f)
                quadTo(833f, 422f, 840f, 472f)
                close()
            }
        }.build()
        return _RotateRight!!
    }

@Suppress("ObjectPropertyName")
private var _RotateRight: ImageVector? = null
