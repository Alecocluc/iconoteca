package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ConnectingAirports: ImageVector
    get() {
        if (_ConnectingAirports != null) {
            return _ConnectingAirports!!
        }
        _ConnectingAirports = ImageVector.Builder(
            name = "ConnectingAirports",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.93f, 10.6f)
                curveToRelative(0.39f, 0f, 0.66f, 0.37f, 0.55f, 0.74f)
                lineTo(15.4f, 15f)
                horizontalLineToRelative(2.85f)
                lineToRelative(0.59f, -0.78f)
                curveToRelative(0.1f, -0.14f, 0.26f, -0.22f, 0.43f, -0.22f)
                curveToRelative(0.36f, 0f, 0.62f, 0.35f, 0.52f, 0.7f)
                lineTo(19.4f, 16f)
                lineToRelative(0.39f, 1.3f)
                curveToRelative(0.1f, 0.35f, -0.16f, 0.7f, -0.52f, 0.7f)
                curveToRelative(-0.17f, 0f, -0.33f, -0.08f, -0.43f, -0.22f)
                lineToRelative(-0.59f, -0.78f)
                horizontalLineTo(15.4f)
                lineToRelative(1.08f, 3.66f)
                curveToRelative(0.11f, 0.37f, -0.17f, 0.74f, -0.55f, 0.74f)
                curveToRelative(-0.2f, 0f, -0.39f, -0.11f, -0.5f, -0.28f)
                lineTo(13f, 17f)
                horizontalLineToRelative(-2.97f)
                curveToRelative(-0.53f, 0f, -1f, -0.4f, -1.03f, -0.93f)
                curveToRelative(-0.04f, -0.59f, 0.43f, -1.07f, 1f, -1.07f)
                horizontalLineToRelative(3f)
                lineToRelative(2.43f, -4.12f)
                curveToRelative(0.11f, -0.17f, 0.3f, -0.28f, 0.5f, -0.28f)
                close()
                moveToRelative(-7.86f, -8f)
                curveToRelative(-0.39f, 0f, -0.66f, 0.37f, -0.55f, 0.74f)
                lineTo(8.6f, 7f)
                horizontalLineTo(5.75f)
                lineToRelative(-0.59f, -0.78f)
                arcTo(0.526f, 0.526f, 0f, false, false, 4.73f, 6f)
                curveToRelative(-0.36f, 0f, -0.62f, 0.35f, -0.52f, 0.7f)
                lineTo(4.6f, 8f)
                lineToRelative(-0.39f, 1.3f)
                curveToRelative(-0.1f, 0.35f, 0.16f, 0.7f, 0.52f, 0.7f)
                curveToRelative(0.17f, 0f, 0.33f, -0.08f, 0.43f, -0.22f)
                lineTo(5.75f, 9f)
                horizontalLineTo(8.6f)
                lineToRelative(-1.08f, 3.66f)
                curveToRelative(-0.11f, 0.37f, 0.17f, 0.74f, 0.55f, 0.74f)
                curveToRelative(0.2f, 0f, 0.39f, -0.11f, 0.5f, -0.28f)
                lineTo(11f, 9f)
                horizontalLineToRelative(2.97f)
                curveToRelative(0.53f, 0f, 1f, -0.4f, 1.03f, -0.93f)
                curveToRelative(0.04f, -0.59f, -0.43f, -1.07f, -1f, -1.07f)
                horizontalLineToRelative(-3f)
                lineTo(8.57f, 2.88f)
                arcToRelative(0.605f, 0.605f, 0f, false, false, -0.5f, -0.28f)
                close()
            }
        }.build()
        return _ConnectingAirports!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectingAirports: ImageVector? = null
