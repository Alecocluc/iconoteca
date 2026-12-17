package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonArrowUpFromLine: ImageVector
    get() {
        if (_PersonArrowUpFromLine != null) {
            return _PersonArrowUpFromLine!!
        }
        _PersonArrowUpFromLine = ImageVector.Builder(
            name = "PersonArrowUpFromLine",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, -32f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
                moveTo(318.3f, 299.1f)
                lineToRelative(-46.3f, -62.4f)
                lineToRelative(0f, 243.3f)
                lineToRelative(272f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 544f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -243.3f)
                lineToRelative(-46.3f, 62.4f)
                curveToRelative(-10.5f, 14.2f, -30.6f, 17.2f, -44.8f, 6.6f)
                reflectiveCurveToRelative(-17.2f, -30.6f, -6.6f, -44.8f)
                lineToRelative(70.5f, -95f)
                curveTo(110f, 132f, 149.7f, 112f, 192f, 112f)
                reflectiveCurveToRelative(82f, 20f, 107.2f, 53.9f)
                lineToRelative(70.5f, 95f)
                curveToRelative(10.5f, 14.2f, 7.6f, 34.2f, -6.6f, 44.8f)
                reflectiveCurveToRelative(-34.2f, 7.6f, -44.8f, -6.6f)
                close()
                moveTo(208f, 480f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                reflectiveCurveToRelative(-16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 128f)
                lineToRelative(32f, 0f)
                close()
                moveTo(566.6f, 102.6f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineTo(496f, 77.3f)
                lineTo(496f, 224f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -146.7f)
                lineToRelative(-25.4f, 25.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(80f, -80f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(80f, 80f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                close()
            }
        }.build()
        return _PersonArrowUpFromLine!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArrowUpFromLine: ImageVector? = null
