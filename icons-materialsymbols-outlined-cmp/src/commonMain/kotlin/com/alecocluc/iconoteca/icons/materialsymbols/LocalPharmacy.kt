package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocalPharmacy: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(207f, 525f)
                lineTo(120f, 270f)
                lineTo(120f, 210f)
                lineTo(647f, 210f)
                lineTo(709f, 40f)
                lineTo(777f, 67f)
                lineTo(725f, 210f)
                lineTo(840f, 210f)
                lineTo(840f, 270f)
                lineTo(752f, 525f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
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
                moveTo(480f, 525f)
                close()
            }
        }.build()
        return _LocalPharmacy!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPharmacy: ImageVector? = null
