package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Azm: ImageVector
    get() {
        if (_Azm != null) {
            return _Azm!!
        }
        _Azm = ImageVector.Builder(
            name = "Azm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 869f)
                quadTo(437f, 883f, 418.5f, 875.34f)
                quadTo(400f, 867.69f, 400f, 848f)
                lineTo(400f, 560f)
                lineTo(112f, 560f)
                quadTo(92.31f, 560f, 84.66f, 541.5f)
                quadTo(77f, 523f, 91f, 509f)
                lineTo(422f, 178f)
                quadTo(430f, 170f, 441.28f, 165f)
                quadTo(452.56f, 160f, 465f, 160f)
                lineTo(740f, 160f)
                quadTo(764.75f, 160f, 782.38f, 177.62f)
                quadTo(800f, 195.25f, 800f, 220f)
                lineTo(800f, 495f)
                quadTo(800f, 507.44f, 795f, 518.72f)
                quadTo(790f, 530f, 782f, 538f)
                lineTo(451f, 869f)
                close()
                moveTo(630f, 360f)
                lineTo(630f, 606f)
                lineTo(740f, 496f)
                lineTo(740f, 220f)
                lineTo(464f, 220f)
                lineTo(354f, 330f)
                lineTo(600f, 330f)
                quadTo(612.75f, 330f, 621.38f, 338.62f)
                quadTo(630f, 347.25f, 630f, 360f)
                close()
                moveTo(460f, 530f)
                lineTo(460f, 776f)
                lineTo(570f, 666f)
                lineTo(570f, 390f)
                lineTo(294f, 390f)
                lineTo(184f, 500f)
                lineTo(430f, 500f)
                quadTo(442.75f, 500f, 451.38f, 508.62f)
                quadTo(460f, 517.25f, 460f, 530f)
                close()
            }
        }.build()
        return _Azm!!
    }

@Suppress("ObjectPropertyName")
private var _Azm: ImageVector? = null
