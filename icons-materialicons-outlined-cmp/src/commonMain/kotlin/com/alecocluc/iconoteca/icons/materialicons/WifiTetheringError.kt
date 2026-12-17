package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WifiTetheringError: ImageVector
    get() {
        if (_WifiTetheringError != null) {
            return _WifiTetheringError!!
        }
        _WifiTetheringError = ImageVector.Builder(
            name = "WifiTetheringError",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                curveToRelative(-3.31f, 0f, -6f, 2.69f, -6f, 6f)
                curveToRelative(0f, 1.66f, 0.68f, 3.15f, 1.76f, 4.24f)
                lineToRelative(1.42f, -1.42f)
                arcTo(3.934f, 3.934f, 0f, false, true, 8f, 13f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                curveToRelative(0f, 1.11f, -0.45f, 2.1f, -1.18f, 2.82f)
                lineToRelative(1.42f, 1.42f)
                arcTo(6.003f, 6.003f, 0f, false, false, 18f, 13f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(0f, -4f)
                curveTo(6.48f, 3f, 2f, 7.48f, 2f, 13f)
                curveToRelative(0f, 2.76f, 1.12f, 5.26f, 2.93f, 7.07f)
                lineToRelative(1.42f, -1.42f)
                arcTo(7.94f, 7.94f, 0f, false, true, 4f, 13f)
                curveToRelative(0f, -4.42f, 3.58f, -8f, 8f, -8f)
                curveToRelative(2.53f, 0f, 4.78f, 1.17f, 6.24f, 3f)
                horizontalLineToRelative(2.42f)
                curveTo(18.93f, 5.01f, 15.7f, 3f, 12f, 3f)
                close()
                moveToRelative(0f, 8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                curveToRelative(0f, 0.55f, 0.23f, 1.05f, 0.59f, 1.41f)
                curveToRelative(0.36f, 0.36f, 0.86f, 0.59f, 1.41f, 0.59f)
                reflectiveCurveToRelative(1.05f, -0.23f, 1.41f, -0.59f)
                curveToRelative(0.36f, -0.36f, 0.59f, -0.86f, 0.59f, -1.41f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(8f, -1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _WifiTetheringError!!
    }

@Suppress("ObjectPropertyName")
private var _WifiTetheringError: ImageVector? = null
