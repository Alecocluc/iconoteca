package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DeleteHistory: ImageVector
    get() {
        if (_DeleteHistory != null) {
            return _DeleteHistory!!
        }
        _DeleteHistory = ImageVector.Builder(
            name = "DeleteHistory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(670f, 840f)
                lineTo(628f, 798f)
                lineTo(712f, 714f)
                lineTo(628f, 630f)
                lineTo(670f, 588f)
                lineTo(754f, 672f)
                lineTo(838f, 588f)
                lineTo(880f, 630f)
                lineTo(797f, 714f)
                lineTo(880f, 798f)
                lineTo(838f, 840f)
                lineTo(754f, 757f)
                lineTo(670f, 840f)
                close()
                moveTo(477f, 840f)
                quadTo(328f, 840f, 224f, 734.5f)
                quadTo(120f, 629f, 120f, 479f)
                lineTo(180f, 479f)
                quadTo(180f, 604f, 266f, 692f)
                quadTo(352f, 780f, 477f, 780f)
                quadTo(501f, 780f, 523.5f, 776.5f)
                quadTo(546f, 773f, 568f, 766f)
                lineTo(568f, 828f)
                quadTo(546f, 834f, 523f, 837f)
                quadTo(500f, 840f, 477f, 840f)
                close()
                moveTo(142f, 353f)
                lineTo(142f, 145f)
                lineTo(202f, 145f)
                lineTo(202f, 251f)
                quadTo(254f, 190f, 325.5f, 155f)
                quadTo(397f, 120f, 477f, 120f)
                quadTo(628f, 120f, 734f, 224f)
                quadTo(840f, 328f, 840f, 478f)
                lineTo(840f, 488f)
                lineTo(780f, 488f)
                lineTo(780f, 475f)
                quadTo(780f, 351f, 691f, 265.5f)
                quadTo(602f, 180f, 477f, 180f)
                quadTo(409f, 180f, 349.5f, 211f)
                quadTo(290f, 242f, 246f, 293f)
                lineTo(351f, 293f)
                lineTo(351f, 353f)
                lineTo(142f, 353f)
                close()
                moveTo(560f, 598f)
                lineTo(451f, 491f)
                lineTo(451f, 277f)
                lineTo(511f, 277f)
                lineTo(511f, 466f)
                lineTo(592f, 545f)
                lineTo(560f, 598f)
                close()
            }
        }.build()
        return _DeleteHistory!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteHistory: ImageVector? = null
