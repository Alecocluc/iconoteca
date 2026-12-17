package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WifiTetheringOff: ImageVector
    get() {
        if (_WifiTetheringOff != null) {
            return _WifiTetheringOff!!
        }
        _WifiTetheringOff = ImageVector.Builder(
            name = "WifiTetheringOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(2.69f, 2.69f)
                arcTo(9.958f, 9.958f, 0f, false, false, 2f, 13f)
                curveToRelative(0f, 2.76f, 1.12f, 5.26f, 2.93f, 7.07f)
                lineToRelative(1.42f, -1.42f)
                arcToRelative(7.957f, 7.957f, 0f, false, true, -0.84f, -10.31f)
                lineToRelative(1.43f, 1.43f)
                arcToRelative(6.003f, 6.003f, 0f, false, false, 0.82f, 7.47f)
                lineToRelative(1.42f, -1.42f)
                arcTo(3.934f, 3.934f, 0f, false, true, 8f, 13f)
                curveToRelative(0f, -0.63f, 0.15f, -1.23f, 0.41f, -1.76f)
                lineToRelative(1.61f, 1.61f)
                curveToRelative(0f, 0.05f, -0.02f, 0.1f, -0.02f, 0.15f)
                curveToRelative(0f, 0.55f, 0.23f, 1.05f, 0.59f, 1.41f)
                curveToRelative(0.36f, 0.36f, 0.86f, 0.59f, 1.41f, 0.59f)
                curveToRelative(0.05f, 0f, 0.1f, -0.01f, 0.16f, -0.02f)
                lineToRelative(7.62f, 7.62f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(17.7f, 14.87f)
                curveToRelative(0.19f, -0.59f, 0.3f, -1.22f, 0.3f, -1.87f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                curveToRelative(-0.65f, 0f, -1.28f, 0.1f, -1.87f, 0.3f)
                lineToRelative(1.71f, 1.71f)
                curveTo(11.89f, 9f, 11.95f, 9f, 12f, 9f)
                curveToRelative(2.21f, 0f, 4f, 1.79f, 4f, 4f)
                curveToRelative(0f, 0.05f, 0f, 0.11f, -0.01f, 0.16f)
                lineToRelative(1.71f, 1.71f)
                close()
                moveTo(12f, 5f)
                curveToRelative(4.42f, 0f, 8f, 3.58f, 8f, 8f)
                curveToRelative(0f, 1.22f, -0.27f, 2.37f, -0.77f, 3.4f)
                lineToRelative(1.49f, 1.49f)
                arcTo(9.953f, 9.953f, 0f, false, false, 22f, 13f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-1.78f, 0f, -3.44f, 0.46f, -4.89f, 1.28f)
                lineToRelative(1.48f, 1.48f)
                curveTo(9.63f, 5.27f, 10.78f, 5f, 12f, 5f)
                close()
            }
        }.build()
        return _WifiTetheringOff!!
    }

@Suppress("ObjectPropertyName")
private var _WifiTetheringOff: ImageVector? = null
