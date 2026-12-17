package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Subscript: ImageVector
    get() {
        if (_Subscript != null) {
            return _Subscript!!
        }
        _Subscript = ImageVector.Builder(
            name = "Subscript",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 64f)
                curveTo(78.3f, 64f, 64f, 78.3f, 64f, 96f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(15.3f, 0f)
                lineToRelative(89.6f, 128f)
                lineToRelative(-89.6f, 128f)
                lineToRelative(-15.3f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(10.4f, 0f, 20.2f, -5.1f, 26.2f, -13.6f)
                lineTo(240f, 311.8f)
                lineTo(325.8f, 434.4f)
                curveToRelative(6f, 8.6f, 15.8f, 13.6f, 26.2f, 13.6f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-15.3f, 0f)
                lineToRelative(-89.6f, -128f)
                lineToRelative(89.6f, -128f)
                lineToRelative(15.3f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-10.4f, 0f, -20.2f, 5.1f, -26.2f, 13.6f)
                lineTo(240f, 200.2f)
                lineTo(154.2f, 77.6f)
                curveTo(148.2f, 69.1f, 138.4f, 64f, 128f, 64f)
                lineTo(96f, 64f)
                close()
                moveTo(544f, 320f)
                curveToRelative(0f, -11.1f, -5.7f, -21.4f, -15.2f, -27.2f)
                reflectiveCurveToRelative(-21.2f, -6.4f, -31.1f, -1.4f)
                lineToRelative(-32f, 16f)
                curveToRelative(-15.8f, 7.9f, -22.2f, 27.1f, -14.3f, 42.9f)
                curveToRelative(5.6f, 11.2f, 16.9f, 17.7f, 28.6f, 17.7f)
                lineToRelative(0f, 80f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -128f)
                close()
            }
        }.build()
        return _Subscript!!
    }

@Suppress("ObjectPropertyName")
private var _Subscript: ImageVector? = null
