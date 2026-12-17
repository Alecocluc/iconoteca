package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MedicationLiquid: ImageVector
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
                moveTo(150f, 120f)
                lineTo(570f, 120f)
                quadTo(583f, 120f, 591.5f, 128.5f)
                quadTo(600f, 137f, 600f, 150f)
                quadTo(600f, 163f, 591.5f, 171.5f)
                quadTo(583f, 180f, 570f, 180f)
                lineTo(150f, 180f)
                quadTo(137f, 180f, 128.5f, 171.5f)
                quadTo(120f, 163f, 120f, 150f)
                quadTo(120f, 137f, 128.5f, 128.5f)
                quadTo(137f, 120f, 150f, 120f)
                close()
                moveTo(310f, 590f)
                lineTo(310f, 640f)
                quadTo(310f, 661f, 324.5f, 675.5f)
                quadTo(339f, 690f, 360f, 690f)
                quadTo(381f, 690f, 395.5f, 675.5f)
                quadTo(410f, 661f, 410f, 640f)
                lineTo(410f, 590f)
                lineTo(460f, 590f)
                quadTo(481f, 590f, 495.5f, 575.5f)
                quadTo(510f, 561f, 510f, 540f)
                quadTo(510f, 519f, 495.5f, 504.5f)
                quadTo(481f, 490f, 460f, 490f)
                lineTo(410f, 490f)
                lineTo(410f, 440f)
                quadTo(410f, 419f, 395.5f, 404.5f)
                quadTo(381f, 390f, 360f, 390f)
                quadTo(339f, 390f, 324.5f, 404.5f)
                quadTo(310f, 419f, 310f, 440f)
                lineTo(310f, 490f)
                lineTo(260f, 490f)
                quadTo(239f, 490f, 224.5f, 504.5f)
                quadTo(210f, 519f, 210f, 540f)
                quadTo(210f, 561f, 224.5f, 575.5f)
                quadTo(239f, 590f, 260f, 590f)
                lineTo(310f, 590f)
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
                quadTo(840f, 822f, 831.5f, 831f)
                quadTo(823f, 840f, 810f, 840f)
                quadTo(798f, 840f, 789f, 831f)
                quadTo(780f, 822f, 780f, 810f)
                lineTo(780f, 534f)
                close()
            }
        }.build()
        return _MedicationLiquid!!
    }

@Suppress("ObjectPropertyName")
private var _MedicationLiquid: ImageVector? = null
