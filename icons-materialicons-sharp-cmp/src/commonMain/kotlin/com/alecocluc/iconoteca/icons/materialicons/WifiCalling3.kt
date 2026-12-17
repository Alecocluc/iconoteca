package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WifiCalling3: ImageVector
    get() {
        if (_WifiCalling3 != null) {
            return _WifiCalling3!!
        }
        _WifiCalling3 = ImageVector.Builder(
            name = "WifiCalling3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.49f, 3f)
                curveToRelative(-2.21f, 0f, -4.21f, 0.9f, -5.66f, 2.34f)
                lineToRelative(1.06f, 1.06f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 9.18f, 0f)
                lineToRelative(1.06f, -1.06f)
                arcTo(7.932f, 7.932f, 0f, false, false, 16.49f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.03f, 7.46f)
                arcToRelative(5.022f, 5.022f, 0f, false, false, -7.08f, 0f)
                lineToRelative(1.06f, 1.06f)
                curveToRelative(0.63f, -0.63f, 1.51f, -1.03f, 2.47f, -1.03f)
                reflectiveCurveToRelative(1.84f, 0.39f, 2.47f, 1.03f)
                lineToRelative(1.08f, -1.06f)
                close()
                moveToRelative(-4.95f, 2.13f)
                lineTo(16.49f, 11f)
                lineToRelative(1.41f, -1.41f)
                curveToRelative(-0.36f, -0.37f, -0.86f, -0.59f, -1.41f, -0.59f)
                reflectiveCurveToRelative(-1.05f, 0.22f, -1.41f, 0.59f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 15f)
                lineToRelative(-5f, -1f)
                lineToRelative(-2.9f, 2.9f)
                curveToRelative(-2.5f, -1.43f, -4.57f, -3.5f, -6f, -6f)
                lineTo(10f, 8f)
                lineTo(9f, 3f)
                horizontalLineTo(3f)
                curveToRelative(0f, 3.28f, 0.89f, 6.35f, 2.43f, 9f)
                curveToRelative(1.58f, 2.73f, 3.85f, 4.99f, 6.57f, 6.57f)
                curveTo(14.65f, 20.1f, 17.72f, 21f, 21f, 21f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _WifiCalling3!!
    }

@Suppress("ObjectPropertyName")
private var _WifiCalling3: ImageVector? = null
