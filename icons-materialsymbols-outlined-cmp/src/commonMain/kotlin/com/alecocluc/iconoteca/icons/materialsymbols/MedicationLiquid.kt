package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MedicationLiquid: ImageVector
    get() {
        if (_MedicationLiquid != null) {
            return _MedicationLiquid!!
        }
        _MedicationLiquid = ImageVector.Builder(
            name = "MedicationLiquid",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(600f, 120f)
                lineTo(600f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(310f, 690f)
                lineTo(410f, 690f)
                lineTo(410f, 590f)
                lineTo(510f, 590f)
                lineTo(510f, 490f)
                lineTo(410f, 490f)
                lineTo(410f, 390f)
                lineTo(310f, 390f)
                lineTo(310f, 490f)
                lineTo(210f, 490f)
                lineTo(210f, 590f)
                lineTo(310f, 590f)
                lineTo(310f, 690f)
                close()
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(580f, 240f)
                quadTo(604f, 240f, 622f, 258f)
                quadTo(640f, 276f, 640f, 300f)
                lineTo(640f, 780f)
                quadTo(640f, 804f, 622f, 822f)
                quadTo(604f, 840f, 580f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(580f, 780f)
                lineTo(580f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                close()
                moveTo(780f, 534f)
                quadTo(745f, 517f, 722.5f, 479f)
                quadTo(700f, 441f, 700f, 390f)
                quadTo(700f, 327f, 732f, 283.5f)
                quadTo(764f, 240f, 810f, 240f)
                quadTo(856f, 240f, 888f, 283.5f)
                quadTo(920f, 327f, 920f, 390f)
                quadTo(920f, 441f, 897.5f, 479f)
                quadTo(875f, 517f, 840f, 534f)
                lineTo(840f, 810f)
                quadTo(840f, 822f, 831.38f, 831f)
                quadTo(822.75f, 840f, 810f, 840f)
                quadTo(798f, 840f, 789f, 831f)
                quadTo(780f, 822f, 780f, 810f)
                lineTo(780f, 534f)
                close()
                moveTo(842.5f, 456f)
                quadTo(860f, 432f, 860f, 390f)
                quadTo(860f, 348f, 842.5f, 324f)
                quadTo(825f, 300f, 810f, 300f)
                quadTo(795f, 300f, 777.5f, 324f)
                quadTo(760f, 348f, 760f, 390f)
                quadTo(760f, 432f, 777.5f, 456f)
                quadTo(795f, 480f, 810f, 480f)
                quadTo(825f, 480f, 842.5f, 456f)
                close()
                moveTo(360f, 540f)
                close()
                moveTo(810f, 390f)
                close()
            }
        }.build()
        return _MedicationLiquid!!
    }

@Suppress("ObjectPropertyName")
private var _MedicationLiquid: ImageVector? = null
