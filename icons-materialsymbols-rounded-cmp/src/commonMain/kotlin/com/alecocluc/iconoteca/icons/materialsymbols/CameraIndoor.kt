package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CameraIndoor: ImageVector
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
                moveTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(459.68f, 135f, 479.84f, 135f)
                quadTo(500f, 135f, 516f, 147f)
                lineTo(776f, 342f)
                quadTo(787.25f, 350.25f, 793.63f, 363f)
                quadTo(800f, 375.75f, 800f, 390f)
                lineTo(800f, 780f)
                quadTo(800f, 804.75f, 782.38f, 822.37f)
                quadTo(764.75f, 840f, 740f, 840f)
                lineTo(220f, 840f)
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
                moveTo(350f, 686f)
                lineTo(528f, 686f)
                quadTo(542.45f, 686f, 552.22f, 676.23f)
                quadTo(562f, 666.45f, 562f, 652f)
                lineTo(562f, 598f)
                lineTo(622f, 629f)
                quadTo(630f, 633f, 637f, 628.57f)
                quadTo(644f, 624.13f, 644f, 616f)
                lineTo(644f, 513f)
                quadTo(644f, 504.87f, 637f, 500.43f)
                quadTo(630f, 496f, 622f, 500f)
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
            }
        }.build()
        return _CameraIndoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraIndoor: ImageVector? = null
