package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Linuxprofessionalinstitute: ImageVector
    get() {
        if (_Linuxprofessionalinstitute != null) {
            return _Linuxprofessionalinstitute!!
        }
        _Linuxprofessionalinstitute = ImageVector.Builder(
            name = "Linuxprofessionalinstitute",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, -0.0002f)
                curveToRelative(-6.6273f, 0f, -12f, 5.3728f, -12f, 11.9997f)
                curveToRelative(0f, 6.627f, 5.3727f, 12.0007f, 12f, 12.0007f)
                reflectiveCurveToRelative(12f, -5.3728f, 12f, -12.0007f)
                reflectiveCurveTo(18.627f, -0.0002f, 12f, -0.0002f)
                close()
                moveToRelative(0f, 20.987f)
                curveToRelative(-4.9632f, 0f, -8.987f, -4.0231f, -8.987f, -8.9866f)
                curveToRelative(0f, -4.9635f, 4.0238f, -8.9867f, 8.987f, -8.9867f)
                curveToRelative(4.9632f, 0f, 8.987f, 4.0235f, 8.987f, 8.9867f)
                curveToRelative(0f, 4.9631f, -4.0238f, 8.9867f, -8.987f, 8.9867f)
                close()
                moveToRelative(5.1043f, -3.0031f)
                lineToRelative(0.7995f, -2.9975f)
                horizontalLineToRelative(-7.1631f)
                lineTo(13.5062f, 4.495f)
                horizontalLineToRelative(-2.9978f)
                lineTo(6.9118f, 17.9837f)
                close()
                moveToRelative(0.2896f, -10.4938f)
                curveToRelative(0f, 0.8225f, -0.6697f, 1.4938f, -1.4938f, 1.4938f)
                reflectiveCurveToRelative(-1.4897f, -0.6716f, -1.4897f, -1.4938f)
                curveToRelative(0f, -0.8223f, 0.6675f, -1.4907f, 1.4897f, -1.4907f)
                reflectiveCurveToRelative(1.4938f, 0.6688f, 1.4938f, 1.4907f)
            }
        }.build()
        return _Linuxprofessionalinstitute!!
    }

@Suppress("ObjectPropertyName")
private var _Linuxprofessionalinstitute: ImageVector? = null
