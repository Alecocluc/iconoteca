package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WifiProtectedSetup: ImageVector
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
                moveTo(16.71f, 5.29f)
                lineTo(19f, 3f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                lineToRelative(2.3f, -2.3f)
                curveToRelative(1.97f, 1.46f, 3.25f, 3.78f, 3.25f, 6.42f)
                curveToRelative(0f, 1.31f, -0.32f, 2.54f, -0.88f, 3.63f)
                curveToRelative(2.33f, -1.52f, 3.88f, -4.14f, 3.88f, -7.13f)
                curveToRelative(0f, -2.52f, -1.11f, -4.77f, -2.84f, -6.33f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.46f, 8.88f)
                curveToRelative(0f, -1.31f, 0.32f, -2.54f, 0.88f, -3.63f)
                arcToRelative(8.479f, 8.479f, 0f, false, false, -3.88f, 7.13f)
                curveToRelative(0f, 2.52f, 1.1f, 4.77f, 2.84f, 6.33f)
                lineTo(5f, 21f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-8f)
                lineToRelative(-2.3f, 2.3f)
                curveToRelative(-1.96f, -1.46f, -3.24f, -3.78f, -3.24f, -6.42f)
                close()
            }
        }.build()
        return _WifiProtectedSetup!!
    }

@Suppress("ObjectPropertyName")
private var _WifiProtectedSetup: ImageVector? = null
