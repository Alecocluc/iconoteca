package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Superscript: ImageVector
    get() {
        if (_Superscript != null) {
            return _Superscript!!
        }
        _Superscript = ImageVector.Builder(
            name = "Superscript",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(544f, 32f)
                curveToRelative(0f, -11.1f, -5.7f, -21.4f, -15.2f, -27.2f)
                reflectiveCurveToRelative(-21.2f, -6.4f, -31.1f, -1.4f)
                lineToRelative(-32f, 16f)
                curveTo(449.9f, 27.3f, 443.5f, 46.5f, 451.4f, 62.3f)
                curveTo(457f, 73.5f, 468.3f, 80f, 480f, 80f)
                lineToRelative(0f, 80f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -128f)
                close()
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
            }
        }.build()
        return _Superscript!!
    }

@Suppress("ObjectPropertyName")
private var _Superscript: ImageVector? = null
