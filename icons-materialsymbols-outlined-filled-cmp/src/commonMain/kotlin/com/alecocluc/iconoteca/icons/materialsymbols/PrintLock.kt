package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PrintLock: ImageVector
    get() {
        if (_PrintLock != null) {
            return _PrintLock!!
        }
        _PrintLock = ImageVector.Builder(
            name = "PrintLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(685f, 840f)
                quadTo(671f, 840f, 660.5f, 829.5f)
                quadTo(650f, 819f, 650f, 805f)
                lineTo(650f, 685f)
                quadTo(650f, 671f, 661.5f, 660.5f)
                quadTo(673f, 650f, 690f, 650f)
                lineTo(690f, 605f)
                quadTo(690f, 574f, 712f, 552f)
                quadTo(734f, 530f, 765f, 530f)
                quadTo(796f, 530f, 818f, 552f)
                quadTo(840f, 574f, 840f, 605f)
                lineTo(840f, 650f)
                quadTo(857f, 650f, 868.5f, 660.5f)
                quadTo(880f, 671f, 880f, 685f)
                lineTo(880f, 805f)
                quadTo(880f, 819f, 869.5f, 829.5f)
                quadTo(859f, 840f, 845f, 840f)
                lineTo(685f, 840f)
                close()
                moveTo(720f, 650f)
                lineTo(810f, 650f)
                lineTo(810f, 605f)
                quadTo(810f, 586f, 797f, 573f)
                quadTo(784f, 560f, 765f, 560f)
                quadTo(746f, 560f, 733f, 573f)
                quadTo(720f, 586f, 720f, 605f)
                lineTo(720f, 650f)
                close()
                moveTo(242f, 840f)
                lineTo(242f, 664f)
                lineTo(80f, 664f)
                lineTo(80f, 418f)
                quadTo(80f, 373f, 110.5f, 342.5f)
                quadTo(141f, 312f, 186f, 312f)
                lineTo(774f, 312f)
                quadTo(819f, 312f, 849.5f, 342.5f)
                quadTo(880f, 373f, 880f, 418f)
                lineTo(880f, 505f)
                quadTo(854f, 488f, 825f, 479.5f)
                quadTo(796f, 471f, 764f, 471f)
                quadTo(703f, 471f, 651.5f, 502.5f)
                quadTo(600f, 534f, 572f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                lineTo(569f, 780f)
                quadTo(577f, 797f, 587.5f, 812f)
                quadTo(598f, 827f, 612f, 840f)
                lineTo(242f, 840f)
                close()
                moveTo(242f, 282f)
                lineTo(242f, 120f)
                lineTo(718f, 120f)
                lineTo(718f, 282f)
                lineTo(242f, 282f)
                close()
            }
        }.build()
        return _PrintLock!!
    }

@Suppress("ObjectPropertyName")
private var _PrintLock: ImageVector? = null
