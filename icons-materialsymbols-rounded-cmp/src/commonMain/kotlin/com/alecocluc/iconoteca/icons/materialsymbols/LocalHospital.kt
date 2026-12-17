package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocalHospital: ImageVector
    get() {
        if (_LocalHospital != null) {
            return _LocalHospital!!
        }
        _LocalHospital = ImageVector.Builder(
            name = "LocalHospital",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(435f, 525f)
                lineTo(435f, 636f)
                quadTo(435f, 654.75f, 448.18f, 667.87f)
                quadTo(461.35f, 681f, 480.18f, 681f)
                quadTo(499f, 681f, 512f, 667.87f)
                quadTo(525f, 654.75f, 525f, 636f)
                lineTo(525f, 525f)
                lineTo(636f, 525f)
                quadTo(654.75f, 525f, 667.88f, 511.82f)
                quadTo(681f, 498.65f, 681f, 479.82f)
                quadTo(681f, 461f, 667.88f, 448f)
                quadTo(654.75f, 435f, 636f, 435f)
                lineTo(525f, 435f)
                lineTo(525f, 324f)
                quadTo(525f, 305.25f, 511.82f, 292.12f)
                quadTo(498.65f, 279f, 479.82f, 279f)
                quadTo(461f, 279f, 448f, 292.12f)
                quadTo(435f, 305.25f, 435f, 324f)
                lineTo(435f, 435f)
                lineTo(324f, 435f)
                quadTo(305.25f, 435f, 292.13f, 448.18f)
                quadTo(279f, 461.35f, 279f, 480.18f)
                quadTo(279f, 499f, 292.13f, 512f)
                quadTo(305.25f, 525f, 324f, 525f)
                lineTo(435f, 525f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _LocalHospital!!
    }

@Suppress("ObjectPropertyName")
private var _LocalHospital: ImageVector? = null
