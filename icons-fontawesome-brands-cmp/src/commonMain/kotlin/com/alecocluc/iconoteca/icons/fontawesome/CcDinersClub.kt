package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CcDinersClub: ImageVector
    get() {
        if (_CcDinersClub != null) {
            return _CcDinersClub!!
        }
        _CcDinersClub = ImageVector.Builder(
            name = "CcDinersClub",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.7f, 79.9f)
                arcToRelative(175.8f, 175.8f, 0f, true, false, 0f, 351.6f)
                arcToRelative(175.8f, 175.8f, 0f, true, false, 0f, -351.6f)
                close()
                moveTo(199.8f, 359.5f)
                curveToRelative(-41.7f, -15.9f, -71.4f, -56.4f, -71.4f, -103.8f)
                reflectiveCurveToRelative(29.7f, -87.9f, 71.4f, -104.1f)
                lineToRelative(0f, 207.9f)
                close()
                moveToRelative(79.8f, 0.3f)
                lineToRelative(0f, -208.2f)
                curveToRelative(41.7f, 16.2f, 71.4f, 56.7f, 71.4f, 104.1f)
                reflectiveCurveToRelative(-29.7f, 87.9f, -71.4f, 104.1f)
                close()
                moveTo(528f, 32f)
                lineTo(48f, 32f)
                curveTo(21.5f, 32f, 0f, 53.5f, 0f, 80f)
                lineTo(0f, 432f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(480f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                close()
                moveTo(329.7f, 448f)
                lineToRelative(-90.3f, 0f)
                curveTo(133.2f, 448f, 45.6f, 362.5f, 45.6f, 257.8f)
                curveTo(45.6f, 143.2f, 133.2f, 64f, 239.4f, 64f)
                lineToRelative(90.3f, 0f)
                curveToRelative(105f, 0f, 200.7f, 79.2f, 200.7f, 193.8f)
                curveToRelative(0f, 104.7f, -95.7f, 190.2f, -200.7f, 190.2f)
                close()
            }
        }.build()
        return _CcDinersClub!!
    }

@Suppress("ObjectPropertyName")
private var _CcDinersClub: ImageVector? = null
