package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalPharmacy: ImageVector
    get() {
        if (_LocalPharmacy != null) {
            return _LocalPharmacy!!
        }
        _LocalPharmacy = ImageVector.Builder(
            name = "LocalPharmacy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(183f, 840f)
                quadTo(151.85f, 840f, 134.43f, 815f)
                quadTo(117f, 790f, 127f, 761f)
                lineTo(207f, 525f)
                lineTo(127f, 289f)
                quadTo(117f, 260f, 134.43f, 235f)
                quadTo(151.85f, 210f, 183f, 210f)
                lineTo(647f, 210f)
                lineTo(696f, 75f)
                quadTo(701f, 61f, 715.5f, 54.5f)
                quadTo(730f, 48f, 744f, 53.5f)
                quadTo(758f, 59f, 764f, 72.5f)
                quadTo(770f, 86f, 765f, 100f)
                lineTo(725f, 210f)
                lineTo(777f, 210f)
                quadTo(808.15f, 210f, 825.57f, 235.5f)
                quadTo(843f, 261f, 833f, 290f)
                lineTo(752f, 525f)
                lineTo(833f, 760f)
                quadTo(843f, 789f, 825.57f, 814.5f)
                quadTo(808.15f, 840f, 777f, 840f)
                lineTo(183f, 840f)
                close()
                moveTo(452f, 679f)
                lineTo(512f, 679f)
                lineTo(512f, 555f)
                lineTo(636f, 555f)
                lineTo(636f, 495f)
                lineTo(512f, 495f)
                lineTo(512f, 371f)
                lineTo(452f, 371f)
                lineTo(452f, 495f)
                lineTo(328f, 495f)
                lineTo(328f, 555f)
                lineTo(452f, 555f)
                lineTo(452f, 679f)
                close()
                moveTo(182f, 780f)
                lineTo(778f, 780f)
                lineTo(690f, 525f)
                lineTo(778f, 270f)
                lineTo(182f, 270f)
                lineTo(270f, 525f)
                lineTo(182f, 780f)
                close()
                moveTo(182f, 780f)
                lineTo(270f, 525f)
                lineTo(182f, 270f)
                lineTo(778f, 270f)
                lineTo(690f, 525f)
                lineTo(778f, 780f)
                lineTo(182f, 780f)
                close()
            }
        }.build()
        return _LocalPharmacy!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPharmacy: ImageVector? = null
