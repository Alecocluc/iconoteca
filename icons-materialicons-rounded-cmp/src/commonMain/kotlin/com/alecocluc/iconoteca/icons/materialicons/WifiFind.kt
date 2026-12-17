package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WifiFind: ImageVector
    get() {
        if (_WifiFind != null) {
            return _WifiFind!!
        }
        _WifiFind = ImageVector.Builder(
            name = "WifiFind",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 14f)
                curveToRelative(0f, -3.36f, 2.64f, -6f, 6f, -6f)
                curveToRelative(2.2f, 0f, 4.08f, 1.13f, 5.13f, 2.86f)
                lineToRelative(0.36f, -0.37f)
                curveToRelative(0.86f, -0.86f, 0.76f, -2.27f, -0.2f, -3.01f)
                arcTo(16.887f, 16.887f, 0f, false, false, 12f, 4f)
                curveTo(8.13f, 4f, 4.56f, 5.3f, 1.71f, 7.48f)
                curveToRelative(-0.96f, 0.74f, -1.06f, 2.15f, -0.2f, 3.01f)
                lineToRelative(9.08f, 9.09f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineToRelative(0.45f, -0.45f)
                curveTo(12.14f, 18.09f, 11f, 16.2f, 11f, 14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.44f, 16.03f)
                curveToRelative(0.35f, -0.59f, 0.56f, -1.28f, 0.56f, -2.03f)
                curveToRelative(0f, -2.24f, -1.76f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.76f, -4f, 4f)
                reflectiveCurveToRelative(1.76f, 4f, 4f, 4f)
                curveToRelative(0.75f, 0f, 1.44f, -0.21f, 2.03f, -0.56f)
                lineToRelative(1.85f, 1.85f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-1.85f, -1.85f)
                close()
                moveTo(17f, 16f)
                curveToRelative(-1.12f, 0f, -2f, -0.88f, -2f, -2f)
                reflectiveCurveToRelative(0.88f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.88f, 2f, 2f)
                reflectiveCurveToRelative(-0.88f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _WifiFind!!
    }

@Suppress("ObjectPropertyName")
private var _WifiFind: ImageVector? = null
