package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WifiProtectedSetup: ImageVector
    get() {
        if (_WifiProtectedSetup != null) {
            return _WifiProtectedSetup!!
        }
        _WifiProtectedSetup = ImageVector.Builder(
            name = "WifiProtectedSetup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.7f, 5.3f)
                lineToRelative(1.44f, -1.44f)
                curveToRelative(0.32f, -0.32f, 0.09f, -0.85f, -0.35f, -0.85f)
                horizontalLineTo(11.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineTo(9.8f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineTo(13.3f, 8.7f)
                curveToRelative(1.97f, 1.46f, 3.25f, 3.78f, 3.25f, 6.42f)
                curveToRelative(0f, 0.66f, -0.08f, 1.31f, -0.24f, 1.92f)
                curveToRelative(-0.12f, 0.5f, 0.48f, 0.86f, 0.84f, 0.49f)
                arcToRelative(8.474f, 8.474f, 0f, false, false, 2.4f, -5.91f)
                curveToRelative(0f, -2.51f, -1.11f, -4.76f, -2.85f, -6.32f)
                close()
                moveToRelative(-4.55f, 8.56f)
                lineTo(10.7f, 15.3f)
                curveToRelative(-1.97f, -1.46f, -3.25f, -3.78f, -3.25f, -6.42f)
                curveToRelative(0f, -0.66f, 0.08f, -1.31f, 0.24f, -1.92f)
                curveToRelative(0.12f, -0.5f, -0.48f, -0.86f, -0.84f, -0.49f)
                arcToRelative(8.474f, 8.474f, 0f, false, false, 0.44f, 12.24f)
                lineToRelative(-1.44f, 1.44f)
                curveToRelative(-0.32f, 0.32f, -0.09f, 0.85f, 0.35f, 0.85f)
                horizontalLineToRelative(6.29f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-6.29f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.84f, -0.35f)
                close()
            }
        }.build()
        return _WifiProtectedSetup!!
    }

@Suppress("ObjectPropertyName")
private var _WifiProtectedSetup: ImageVector? = null
