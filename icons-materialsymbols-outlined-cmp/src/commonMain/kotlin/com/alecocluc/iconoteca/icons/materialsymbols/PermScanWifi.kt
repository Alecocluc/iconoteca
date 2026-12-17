package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PermScanWifi: ImageVector
    get() {
        if (_PermScanWifi != null) {
            return _PermScanWifi!!
        }
        _PermScanWifi = ImageVector.Builder(
            name = "PermScanWifi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(480f, 840f)
                close()
                moveTo(480f, 758f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(480f, 758f)
                close()
                moveTo(450f, 615f)
                lineTo(510f, 615f)
                lineTo(510f, 395f)
                lineTo(450f, 395f)
                lineTo(450f, 615f)
                close()
                moveTo(501f, 336f)
                quadTo(510f, 327f, 510f, 315f)
                quadTo(510f, 303f, 501f, 294f)
                quadTo(492f, 285f, 480f, 285f)
                quadTo(468f, 285f, 459f, 294f)
                quadTo(450f, 303f, 450f, 315f)
                quadTo(450f, 327f, 459f, 336f)
                quadTo(468f, 345f, 480f, 345f)
                quadTo(492f, 345f, 501f, 336f)
                close()
                moveTo(480f, 758f)
                close()
            }
        }.build()
        return _PermScanWifi!!
    }

@Suppress("ObjectPropertyName")
private var _PermScanWifi: ImageVector? = null
