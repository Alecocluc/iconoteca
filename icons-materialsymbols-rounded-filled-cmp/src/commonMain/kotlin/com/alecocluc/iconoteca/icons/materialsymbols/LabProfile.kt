package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LabProfile: ImageVector
    get() {
        if (_LabProfile != null) {
            return _LabProfile!!
        }
        _LabProfile = ImageVector.Builder(
            name = "LabProfile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 470f)
                lineTo(610f, 470f)
                quadTo(623f, 470f, 631.5f, 461.5f)
                quadTo(640f, 453f, 640f, 440f)
                quadTo(640f, 427f, 631.5f, 418.5f)
                quadTo(623f, 410f, 610f, 410f)
                lineTo(350f, 410f)
                quadTo(337f, 410f, 328.5f, 418.5f)
                quadTo(320f, 427f, 320f, 440f)
                quadTo(320f, 453f, 328.5f, 461.5f)
                quadTo(337f, 470f, 350f, 470f)
                close()
                moveTo(350f, 310f)
                lineTo(610f, 310f)
                quadTo(623f, 310f, 631.5f, 301.5f)
                quadTo(640f, 293f, 640f, 280f)
                quadTo(640f, 267f, 631.5f, 258.5f)
                quadTo(623f, 250f, 610f, 250f)
                lineTo(350f, 250f)
                quadTo(337f, 250f, 328.5f, 258.5f)
                quadTo(320f, 267f, 320f, 280f)
                quadTo(320f, 293f, 328.5f, 301.5f)
                quadTo(337f, 310f, 350f, 310f)
                close()
                moveTo(798f, 836f)
                lineTo(628f, 614f)
                quadTo(612f, 594f, 589f, 582f)
                quadTo(566f, 570f, 540f, 570f)
                lineTo(160f, 570f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 824f, 799.5f, 828f)
                quadTo(799f, 832f, 798f, 836f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 630f)
                lineTo(540f, 630f)
                quadTo(552f, 630f, 562.5f, 635.5f)
                quadTo(573f, 641f, 581f, 651f)
                lineTo(755f, 878f)
                quadTo(751f, 879f, 747.5f, 879.5f)
                quadTo(744f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
            }
        }.build()
        return _LabProfile!!
    }

@Suppress("ObjectPropertyName")
private var _LabProfile: ImageVector? = null
