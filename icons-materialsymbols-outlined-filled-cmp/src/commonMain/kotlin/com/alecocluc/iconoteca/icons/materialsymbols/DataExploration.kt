package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DataExploration: ImageVector
    get() {
        if (_DataExploration != null) {
            return _DataExploration!!
        }
        _DataExploration = ImageVector.Builder(
            name = "DataExploration",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(798f, 827f)
                quadTo(811f, 827f, 819.5f, 818f)
                quadTo(828f, 809f, 828f, 797f)
                quadTo(828f, 784f, 819f, 775.5f)
                quadTo(810f, 767f, 798f, 767f)
                quadTo(786f, 767f, 777f, 775.5f)
                quadTo(768f, 784f, 768f, 797f)
                quadTo(768f, 809f, 777f, 818f)
                quadTo(786f, 827f, 798f, 827f)
                close()
                moveTo(476f, 880f)
                quadTo(367f, 880f, 278.5f, 828.5f)
                quadTo(190f, 777f, 142f, 696f)
                lineTo(324f, 514f)
                lineTo(456f, 626f)
                lineTo(650f, 433f)
                lineTo(650f, 510f)
                lineTo(710f, 510f)
                lineTo(710f, 330f)
                lineTo(530f, 330f)
                lineTo(530f, 390f)
                lineTo(607f, 390f)
                lineTo(453f, 545f)
                lineTo(321f, 433f)
                lineTo(113f, 641f)
                quadTo(95f, 603f, 87.5f, 561f)
                quadTo(80f, 519f, 80f, 484f)
                quadTo(80f, 401f, 111.5f, 327.5f)
                quadTo(143f, 254f, 197f, 199f)
                quadTo(251f, 144f, 324f, 112f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 112f)
                quadTo(709f, 144f, 763f, 199f)
                quadTo(817f, 254f, 848.5f, 327.5f)
                quadTo(880f, 401f, 880f, 484f)
                lineTo(880f, 798f)
                quadTo(880f, 832f, 856f, 856f)
                quadTo(832f, 880f, 798f, 880f)
                lineTo(476f, 880f)
                close()
            }
        }.build()
        return _DataExploration!!
    }

@Suppress("ObjectPropertyName")
private var _DataExploration: ImageVector? = null
