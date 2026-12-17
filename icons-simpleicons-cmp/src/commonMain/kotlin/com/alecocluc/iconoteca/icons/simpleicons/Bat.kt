package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bat: ImageVector
    get() {
        if (_Bat != null) {
            return _Bat!!
        }
        _Bat = ImageVector.Builder(
            name = "Bat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.3258f, 5.8712f)
                arcToRelative(0.165f, 0.165f, 0f, false, false, -0.0828f, 0.0227f)
                lineTo(0.1628f, 10.6287f)
                arcToRelative(0.3292f, 0.3292f, 0f, false, false, 0f, 0.5682f)
                curveToRelative(0.7296f, 0.4273f, 1.5858f, 0.9285f, 2.9645f, 1.736f)
                lineToRelative(0.0003f, -0.0002f)
                curveToRelative(0.1766f, 0.1035f, 0.3639f, 0.2134f, 0.6667f, 0.3907f)
                curveToRelative(0.3059f, 0.1792f, 1.5546f, 0.9292f, 1.8978f, 1.1352f)
                arcToRelative(0.172f, 0.172f, 0f, false, false, 0.1758f, 0.0011f)
                lineToRelative(3.2446f, -1.892f)
                arcToRelative(0.145f, 0.145f, 0f, false, false, 0.072f, -0.126f)
                arcToRelative(0.146f, 0.146f, 0f, false, false, -0.0725f, -0.1259f)
                curveToRelative(-0.4119f, -0.2378f, -1.2937f, -0.7475f, -1.625f, -0.9419f)
                lineToRelative(-0.7927f, -0.4647f)
                curveToRelative(0.4232f, -0.2457f, 1.222f, -0.7063f, 1.5211f, -0.8811f)
                arcToRelative(0.558f, 0.558f, 0f, false, false, 0.2767f, -0.4819f)
                verticalLineTo(6.0368f)
                arcToRelative(0.1657f, 0.1657f, 0f, false, false, -0.1663f, -0.1656f)
                moveToRelative(7.3487f, 0f)
                arcToRelative(0.1653f, 0.1653f, 0f, false, false, -0.1664f, 0.1656f)
                verticalLineToRelative(3.5094f)
                arcToRelative(0.558f, 0.558f, 0f, false, false, 0.2765f, 0.4819f)
                curveToRelative(0.2955f, 0.1725f, 1.2455f, 0.7276f, 1.5145f, 0.8847f)
                lineToRelative(-3.1644f, 1.8562f)
                arcToRelative(0.246f, 0.246f, 0f, false, true, -0.3706f, -0.212f)
                verticalLineTo(8.2744f)
                arcToRelative(0.19f, 0.19f, 0f, false, false, -0.0917f, -0.1626f)
                arcToRelative(0.19f, 0.19f, 0f, false, false, -0.1863f, -0.0063f)
                curveToRelative(-0.1207f, 0.0626f, -1.0953f, 0.5325f, -1.5392f, 0.7464f)
                curveToRelative(-0.6352f, -0.292f, -1.2494f, -0.5767f, -1.4327f, -0.672f)
                curveToRelative(-0.059f, -0.0306f, -0.126f, -0.0214f, -0.1865f, 0.0063f)
                curveToRelative(-0.0496f, 0.0228f, -0.0915f, 0.0962f, -0.0915f, 0.1627f)
                verticalLineToRelative(4.208f)
                curveToRelative(0f, 0.0883f, 0.0109f, 0.3806f, -0.304f, 0.5623f)
                lineTo(6.638f, 15.0234f)
                lineToRelative(5.3628f, 3.1054f)
                reflectiveCurveToRelative(9.5549f, -5.5958f, 11.8364f, -6.9318f)
                arcToRelative(0.3295f, 0.3295f, 0f, false, false, 0f, -0.5682f)
                lineToRelative(-2.8146f, -1.6493f)
                lineToRelative(0.0003f, -0.0002f)
                lineToRelative(-0.2142f, -0.1252f)
                lineToRelative(-0.002f, -0.0014f)
                lineToRelative(-5.0493f, -2.9587f)
                arcToRelative(0.165f, 0.165f, 0f, false, false, -0.0827f, -0.0227f)
                close()
            }
        }.build()
        return _Bat!!
    }

@Suppress("ObjectPropertyName")
private var _Bat: ImageVector? = null
