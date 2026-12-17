package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RecentPatient: ImageVector
    get() {
        if (_RecentPatient != null) {
            return _RecentPatient!!
        }
        _RecentPatient = ImageVector.Builder(
            name = "RecentPatient",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(295f, 570f, 356.5f, 555f)
                quadTo(418f, 540f, 480f, 540f)
                quadTo(508f, 540f, 535f, 543f)
                quadTo(562f, 546f, 590f, 552f)
                lineTo(590f, 611f)
                quadTo(562f, 605f, 535f, 602.5f)
                quadTo(508f, 600f, 480f, 600f)
                quadTo(423f, 600f, 369.5f, 612f)
                quadTo(316f, 624f, 252f, 654f)
                quadTo(238f, 661f, 229f, 675.5f)
                quadTo(220f, 690f, 220f, 706f)
                lineTo(220f, 740f)
                lineTo(590f, 740f)
                lineTo(590f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(220f, 740f)
                lineTo(590f, 740f)
                lineTo(220f, 740f)
                close()
                moveTo(372f, 437f)
                quadTo(330f, 395f, 330f, 329f)
                quadTo(330f, 263f, 372f, 221f)
                quadTo(414f, 179f, 480f, 179f)
                quadTo(546f, 179f, 588f, 221f)
                quadTo(630f, 263f, 630f, 329f)
                quadTo(630f, 395f, 588f, 437f)
                quadTo(546f, 479f, 480f, 479f)
                quadTo(414f, 479f, 372f, 437f)
                close()
                moveTo(544.5f, 393.5f)
                quadTo(570f, 368f, 570f, 329f)
                quadTo(570f, 290f, 544.5f, 264.5f)
                quadTo(519f, 239f, 480f, 239f)
                quadTo(441f, 239f, 415.5f, 264.5f)
                quadTo(390f, 290f, 390f, 329f)
                quadTo(390f, 368f, 415.5f, 393.5f)
                quadTo(441f, 419f, 480f, 419f)
                quadTo(519f, 419f, 544.5f, 393.5f)
                close()
                moveTo(480f, 329f)
                close()
                moveTo(730f, 922f)
                lineTo(730f, 750f)
                lineTo(650f, 750f)
                lineTo(650f, 530f)
                lineTo(864f, 530f)
                lineTo(784f, 690f)
                lineTo(863f, 690f)
                lineTo(730f, 922f)
                close()
            }
        }.build()
        return _RecentPatient!!
    }

@Suppress("ObjectPropertyName")
private var _RecentPatient: ImageVector? = null
