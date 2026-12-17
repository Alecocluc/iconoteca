package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SensorOccupied: ImageVector
    get() {
        if (_SensorOccupied != null) {
            return _SensorOccupied!!
        }
        _SensorOccupied = ImageVector.Builder(
            name = "SensorOccupied",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 440f)
                quadTo(430f, 440f, 395f, 405f)
                quadTo(360f, 370f, 360f, 320f)
                quadTo(360f, 270f, 395f, 235f)
                quadTo(430f, 200f, 480f, 200f)
                quadTo(530f, 200f, 565f, 235f)
                quadTo(600f, 270f, 600f, 320f)
                quadTo(600f, 370f, 565f, 405f)
                quadTo(530f, 440f, 480f, 440f)
                close()
                moveTo(480f, 380f)
                quadTo(505f, 380f, 522.5f, 362.5f)
                quadTo(540f, 345f, 540f, 320f)
                quadTo(540f, 295f, 522.5f, 277.5f)
                quadTo(505f, 260f, 480f, 260f)
                quadTo(455f, 260f, 437.5f, 277.5f)
                quadTo(420f, 295f, 420f, 320f)
                quadTo(420f, 345f, 437.5f, 362.5f)
                quadTo(455f, 380f, 480f, 380f)
                close()
                moveTo(240f, 680f)
                lineTo(240f, 604f)
                quadTo(240f, 578f, 254f, 559f)
                quadTo(268f, 540f, 300f, 523f)
                quadTo(342f, 501f, 387f, 490.5f)
                quadTo(432f, 480f, 480f, 480f)
                quadTo(528f, 480f, 573f, 490.5f)
                quadTo(618f, 501f, 660f, 523f)
                quadTo(692f, 540f, 706f, 559f)
                quadTo(720f, 578f, 720f, 604f)
                lineTo(720f, 680f)
                lineTo(240f, 680f)
                close()
                moveTo(387f, 553f)
                quadTo(342f, 566f, 300f, 592f)
                lineTo(300f, 620f)
                lineTo(660f, 620f)
                lineTo(660f, 592f)
                quadTo(618f, 566f, 573f, 553f)
                quadTo(528f, 540f, 480f, 540f)
                quadTo(432f, 540f, 387f, 553f)
                close()
                moveTo(867f, 318f)
                quadTo(835f, 242f, 776f, 183f)
                quadTo(717f, 124f, 642f, 92f)
                lineTo(665f, 37f)
                quadTo(752f, 73f, 819f, 140f)
                quadTo(886f, 207f, 923f, 295f)
                lineTo(867f, 318f)
                close()
                moveTo(93f, 318f)
                lineTo(37f, 295f)
                quadTo(74f, 207f, 140.5f, 140.5f)
                quadTo(207f, 74f, 295f, 37f)
                lineTo(318f, 93f)
                quadTo(239f, 126f, 182.5f, 182.5f)
                quadTo(126f, 239f, 93f, 318f)
                close()
                moveTo(295f, 923f)
                quadTo(208f, 887f, 141f, 820f)
                quadTo(74f, 753f, 37f, 665f)
                lineTo(93f, 641f)
                quadTo(126f, 719f, 183f, 776.5f)
                quadTo(240f, 834f, 319f, 867f)
                lineTo(295f, 923f)
                close()
                moveTo(665f, 923f)
                lineTo(642f, 867f)
                quadTo(718f, 835f, 776.5f, 776.5f)
                quadTo(835f, 718f, 867f, 642f)
                lineTo(923f, 665f)
                quadTo(887f, 752f, 820f, 819f)
                quadTo(753f, 886f, 665f, 923f)
                close()
                moveTo(480f, 320f)
                close()
                moveTo(573f, 620f)
                lineTo(660f, 620f)
                lineTo(300f, 620f)
                lineTo(573f, 620f)
                close()
            }
        }.build()
        return _SensorOccupied!!
    }

@Suppress("ObjectPropertyName")
private var _SensorOccupied: ImageVector? = null
