package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CameraIndoor: ImageVector
    get() {
        if (_CameraIndoor != null) {
            return _CameraIndoor!!
        }
        _CameraIndoor = ImageVector.Builder(
            name = "CameraIndoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 686f)
                lineTo(528f, 686f)
                quadTo(542.45f, 686f, 552.22f, 676.23f)
                quadTo(562f, 666.45f, 562f, 652f)
                lineTo(562f, 598f)
                lineTo(644f, 641f)
                lineTo(644f, 488f)
                lineTo(562f, 531f)
                lineTo(562f, 477f)
                quadTo(562f, 462.55f, 552.22f, 452.77f)
                quadTo(542.45f, 443f, 528f, 443f)
                lineTo(350f, 443f)
                quadTo(335.98f, 443f, 326.49f, 452.77f)
                quadTo(317f, 462.55f, 317f, 477f)
                lineTo(317f, 652f)
                quadTo(317f, 666.45f, 326.49f, 676.23f)
                quadTo(335.98f, 686f, 350f, 686f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _CameraIndoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraIndoor: ImageVector? = null
