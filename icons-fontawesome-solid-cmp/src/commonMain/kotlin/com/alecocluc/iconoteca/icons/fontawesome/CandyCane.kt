package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CandyCane: ImageVector
    get() {
        if (_CandyCane != null) {
            return _CandyCane!!
        }
        _CandyCane = ImageVector.Builder(
            name = "CandyCane",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(421.8f, 39.6f)
                curveTo(452f, 85.2f, 456.5f, 142.9f, 435.1f, 192f)
                lineToRelative(-165.4f, 0f)
                lineToRelative(41.4f, -41.4f)
                curveToRelative(0.8f, -0.8f, 1.5f, -1.6f, 2.2f, -2.4f)
                lineTo(421.8f, 39.6f)
                close()
                moveTo(268f, 102.9f)
                curveToRelative(-0.8f, 0.7f, -1.6f, 1.4f, -2.4f, 2.2f)
                lineToRelative(-28.1f, 28.1f)
                curveToRelative(-25f, 25f, -65.5f, 25f, -90.5f, 0f)
                reflectiveCurveToRelative(-25f, -65.5f, 0f, -90.5f)
                lineTo(175f, 14.6f)
                curveTo(229.9f, -40.2f, 314.5f, -46.7f, 376.5f, -5.6f)
                lineTo(268f, 102.9f)
                close()
                moveTo(125.7f, 336f)
                lineToRelative(80f, -80f)
                lineToRelative(181f, 0f)
                lineToRelative(-82.5f, 82.5f)
                lineToRelative(0f, -2.5f)
                lineToRelative(-178.5f, 0f)
                close()
                moveToRelative(117f, 64f)
                lineTo(141.4f, 501.3f)
                curveToRelative(-25f, 25f, -65.5f, 25f, -90.5f, 0f)
                reflectiveCurveToRelative(-25f, -65.5f, 0f, -90.5f)
                lineToRelative(10.7f, -10.7f)
                lineToRelative(181f, 0f)
                close()
            }
        }.build()
        return _CandyCane!!
    }

@Suppress("ObjectPropertyName")
private var _CandyCane: ImageVector? = null
