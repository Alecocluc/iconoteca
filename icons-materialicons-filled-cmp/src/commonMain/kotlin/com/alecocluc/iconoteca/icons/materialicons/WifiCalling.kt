package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.WifiCalling: ImageVector
    get() {
        if (_WifiCalling != null) {
            return _WifiCalling!!
        }
        _WifiCalling = ImageVector.Builder(
            name = "WifiCalling",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4.95f)
                curveTo(21.79f, 4.78f, 19.67f, 3f, 16.5f, 3f)
                curveToRelative(-3.18f, 0f, -5.29f, 1.78f, -5.5f, 1.95f)
                lineTo(16.5f, 12f)
                lineTo(22f, 4.95f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 15.51f)
                curveToRelative(-1.24f, 0f, -2.45f, -0.2f, -3.57f, -0.57f)
                arcToRelative(0.994f, 0.994f, 0f, false, false, -1.02f, 0.24f)
                lineToRelative(-2.2f, 2.2f)
                arcToRelative(15.149f, 15.149f, 0f, false, true, -6.59f, -6.59f)
                lineToRelative(2.2f, -2.2f)
                curveToRelative(0.28f, -0.28f, 0.36f, -0.67f, 0.25f, -1.02f)
                arcTo(11.36f, 11.36f, 0f, false, true, 8.5f, 4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                curveToRelative(0f, 9.39f, 7.61f, 17f, 17f, 17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3.49f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _WifiCalling!!
    }

@Suppress("ObjectPropertyName")
private var _WifiCalling: ImageVector? = null
