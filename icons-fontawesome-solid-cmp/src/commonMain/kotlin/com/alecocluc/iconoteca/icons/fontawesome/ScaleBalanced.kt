package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ScaleBalanced: ImageVector
    get() {
        if (_ScaleBalanced != null) {
            return _ScaleBalanced!!
        }
        _ScaleBalanced = ImageVector.Builder(
            name = "ScaleBalanced",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(398.4f, 96f)
                curveToRelative(-5.2f, 25.8f, -22.9f, 47.1f, -46.4f, 57.3f)
                lineToRelative(0f, 294.7f)
                lineToRelative(160f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-384f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(160f, 0f)
                lineToRelative(0f, -294.7f)
                curveToRelative(-23.5f, -10.3f, -41.2f, -31.6f, -46.4f, -57.3f)
                lineTo(128f, 96f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(128f, 0f)
                curveToRelative(14.6f, -19.4f, 37.8f, -32f, 64f, -32f)
                reflectiveCurveToRelative(49.4f, 12.6f, 64f, 32f)
                close()
                moveToRelative(55.6f, 288f)
                lineTo(584.4f, 320f)
                lineTo(512f, 195.8f)
                lineTo(439.6f, 320f)
                close()
                moveTo(512f, 416f)
                curveToRelative(-62.9f, 0f, -115.2f, -34f, -126f, -78.9f)
                curveToRelative(-2.6f, -11f, 1f, -22.3f, 6.7f, -32.1f)
                lineToRelative(95.2f, -163.2f)
                curveToRelative(5f, -8.6f, 14.2f, -13.8f, 24.1f, -13.8f)
                reflectiveCurveToRelative(19.1f, 5.3f, 24.1f, 13.8f)
                lineToRelative(95.2f, 163.2f)
                curveToRelative(5.7f, 9.8f, 9.3f, 21.1f, 6.7f, 32.1f)
                curveToRelative(-10.8f, 44.8f, -63.1f, 78.9f, -126f, 78.9f)
                close()
                moveTo(126.8f, 195.8f)
                lineTo(54.4f, 320f)
                lineTo(199.3f, 320f)
                lineTo(126.8f, 195.8f)
                close()
                moveTo(0.9f, 337.1f)
                curveToRelative(-2.6f, -11f, 1f, -22.3f, 6.7f, -32.1f)
                lineToRelative(95.2f, -163.2f)
                curveToRelative(5f, -8.6f, 14.2f, -13.8f, 24.1f, -13.8f)
                reflectiveCurveToRelative(19.1f, 5.3f, 24.1f, 13.8f)
                lineToRelative(95.2f, 163.2f)
                curveToRelative(5.7f, 9.8f, 9.3f, 21.1f, 6.7f, 32.1f)
                curveToRelative(-10.8f, 44.8f, -63.1f, 78.9f, -126f, 78.9f)
                reflectiveCurveTo(11.7f, 382f, 0.9f, 337.1f)
                close()
            }
        }.build()
        return _ScaleBalanced!!
    }

@Suppress("ObjectPropertyName")
private var _ScaleBalanced: ImageVector? = null
