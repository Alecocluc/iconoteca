package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AutoDelete: ImageVector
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
                moveTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(261f, 210f)
                close()
                moveTo(448f, 840f)
                lineTo(261f, 840f)
                quadTo(237f, 840f, 219f, 822f)
                quadTo(201f, 804f, 201f, 780f)
                lineTo(201f, 210f)
                lineTo(158f, 210f)
                lineTo(158f, 150f)
                lineTo(347f, 150f)
                lineTo(347f, 120f)
                lineTo(595f, 120f)
                lineTo(595f, 150f)
                lineTo(784f, 150f)
                lineTo(784f, 210f)
                lineTo(741f, 210f)
                lineTo(741f, 401f)
                quadTo(727f, 397f, 711f, 394f)
                quadTo(695f, 391f, 681f, 390f)
                lineTo(681f, 210f)
                lineTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(418f, 780f)
                quadTo(422f, 791f, 431f, 809f)
                quadTo(440f, 827f, 448f, 840f)
                close()
                moveTo(360f, 694f)
                lineTo(390f, 694f)
                quadTo(390f, 616f, 405f, 579f)
                lineTo(420f, 542f)
                lineTo(420f, 295f)
                lineTo(360f, 295f)
                lineTo(360f, 694f)
                close()
                moveTo(523f, 432f)
                quadTo(535f, 424f, 552f, 416.5f)
                quadTo(569f, 409f, 583f, 404f)
                lineTo(583f, 295f)
                lineTo(523f, 295f)
                lineTo(523f, 432f)
                close()
                moveTo(518.5f, 818.99f)
                quadTo(457f, 756.97f, 457f, 668.99f)
                quadTo(457f, 581f, 518.5f, 519.5f)
                quadTo(580f, 458f, 667.99f, 458f)
                quadTo(755.97f, 458f, 817.99f, 519.5f)
                quadTo(880f, 581f, 880f, 668.99f)
                quadTo(880f, 756.97f, 817.99f, 818.99f)
                quadTo(755.97f, 881f, 667.99f, 881f)
                quadTo(580f, 881f, 518.5f, 818.99f)
                close()
                moveTo(733f, 764f)
                lineTo(761f, 736f)
                lineTo(687f, 662f)
                lineTo(687f, 550f)
                lineTo(647f, 550f)
                lineTo(647f, 678f)
                lineTo(733f, 764f)
                close()
            }
        }.build()
        return _AutoDelete!!
    }

@Suppress("ObjectPropertyName")
private var _AutoDelete: ImageVector? = null
