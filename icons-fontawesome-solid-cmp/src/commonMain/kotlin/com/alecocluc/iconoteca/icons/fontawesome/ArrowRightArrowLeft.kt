package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowRightArrowLeft: ImageVector
    get() {
        if (_ArrowRightArrowLeft != null) {
            return _ArrowRightArrowLeft!!
        }
        _ArrowRightArrowLeft = ImageVector.Builder(
            name = "ArrowRightArrowLeft",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(502.6f, 150.6f)
                lineToRelative(-96f, 96f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineTo(402.7f, 160f)
                lineTo(32f, 160f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(370.7f, 0f)
                lineToRelative(-41.4f, -41.4f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(96f, 96f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                close()
                moveToRelative(-397.3f, 352f)
                lineToRelative(-96f, -96f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(96f, -96f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineTo(109.3f, 352f)
                lineTo(480f, 352f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-370.7f, 0f)
                lineToRelative(41.4f, 41.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                close()
            }
        }.build()
        return _ArrowRightArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRightArrowLeft: ImageVector? = null
