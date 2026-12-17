package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AutoDelete: ImageVector
    get() {
        if (_AutoDelete != null) {
            return _AutoDelete!!
        }
        _AutoDelete = ImageVector.Builder(
            name = "AutoDelete",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(347f, 120f)
                lineTo(595f, 120f)
                lineTo(595f, 150f)
                lineTo(784f, 150f)
                lineTo(784f, 210f)
                lineTo(741f, 210f)
                lineTo(741f, 401f)
                quadTo(725f, 396f, 705f, 393f)
                quadTo(685f, 390f, 668f, 390f)
                quadTo(648f, 390f, 625f, 394f)
                quadTo(602f, 398f, 583f, 404f)
                lineTo(583f, 295f)
                lineTo(523f, 295f)
                lineTo(523f, 432f)
                quadTo(493f, 451f, 464.5f, 482.5f)
                quadTo(436f, 514f, 420f, 546f)
                lineTo(420f, 295f)
                lineTo(360f, 295f)
                lineTo(360f, 694f)
                lineTo(392f, 694f)
                quadTo(395f, 730f, 411.5f, 770f)
                quadTo(428f, 810f, 448f, 840f)
                lineTo(261f, 840f)
                quadTo(237f, 840f, 219f, 822f)
                quadTo(201f, 804f, 201f, 780f)
                lineTo(201f, 210f)
                lineTo(158f, 210f)
                lineTo(158f, 150f)
                lineTo(347f, 150f)
                lineTo(347f, 120f)
                close()
                moveTo(668f, 458f)
                quadTo(755.98f, 458f, 817.99f, 519.72f)
                quadTo(880f, 581.43f, 880f, 669f)
                quadTo(880f, 756.98f, 817.99f, 818.99f)
                quadTo(755.97f, 881f, 667.99f, 881f)
                quadTo(580f, 881f, 518.5f, 818.99f)
                quadTo(457f, 756.97f, 457f, 668.99f)
                quadTo(457f, 581f, 518.72f, 519.5f)
                quadTo(580.43f, 458f, 668f, 458f)
                close()
                moveTo(647f, 550f)
                lineTo(647f, 678f)
                lineTo(733f, 764f)
                lineTo(761f, 736f)
                lineTo(687f, 662f)
                lineTo(687f, 550f)
                lineTo(647f, 550f)
                close()
            }
        }.build()
        return _AutoDelete!!
    }

@Suppress("ObjectPropertyName")
private var _AutoDelete: ImageVector? = null
