package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Humerus: ImageVector
    get() {
        if (_Humerus != null) {
            return _Humerus!!
        }
        _Humerus = ImageVector.Builder(
            name = "Humerus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(362f, 880f)
                quadTo(311f, 880f, 275.5f, 845f)
                quadTo(240f, 810f, 240f, 759f)
                quadTo(240f, 734f, 249.5f, 712.5f)
                quadTo(259f, 691f, 276f, 674f)
                lineTo(361f, 591f)
                lineTo(361f, 450f)
                quadTo(361f, 433f, 350.5f, 421f)
                quadTo(340f, 409f, 326f, 400f)
                quadTo(281f, 366f, 260.5f, 327f)
                quadTo(240f, 288f, 240f, 244f)
                quadTo(240f, 173f, 291.5f, 126.5f)
                quadTo(343f, 80f, 410f, 80f)
                quadTo(434f, 80f, 449.5f, 84.5f)
                quadTo(465f, 89f, 477f, 95f)
                quadTo(489f, 100f, 499.5f, 105.5f)
                quadTo(510f, 111f, 519f, 111f)
                quadTo(541f, 111f, 561f, 95f)
                quadTo(572f, 89f, 583f, 84.5f)
                quadTo(594f, 80f, 609f, 80f)
                quadTo(657f, 80f, 688.5f, 113.5f)
                quadTo(720f, 147f, 720f, 195f)
                quadTo(720f, 218f, 710.5f, 241.5f)
                quadTo(701f, 265f, 682f, 284f)
                lineTo(601f, 367f)
                lineTo(601f, 590f)
                lineTo(685f, 674f)
                quadTo(702f, 691f, 711f, 713f)
                quadTo(720f, 735f, 720f, 759f)
                quadTo(720f, 809f, 685.5f, 844.5f)
                quadTo(651f, 880f, 600f, 880f)
                quadTo(577f, 880f, 554.5f, 871f)
                quadTo(532f, 862f, 515f, 845f)
                quadTo(508f, 838f, 499.5f, 834.5f)
                quadTo(491f, 831f, 481f, 831f)
                quadTo(472f, 831f, 463f, 834.5f)
                quadTo(454f, 838f, 447f, 845f)
                quadTo(430f, 862f, 408f, 871f)
                quadTo(386f, 880f, 362f, 880f)
                close()
            }
        }.build()
        return _Humerus!!
    }

@Suppress("ObjectPropertyName")
private var _Humerus: ImageVector? = null
