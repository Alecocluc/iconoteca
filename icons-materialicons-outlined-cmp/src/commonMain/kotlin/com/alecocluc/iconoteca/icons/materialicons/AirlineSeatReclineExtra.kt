package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AirlineSeatReclineExtra: ImageVector
    get() {
        if (_AirlineSeatReclineExtra != null) {
            return _AirlineSeatReclineExtra!!
        }
        _AirlineSeatReclineExtra = ImageVector.Builder(
            name = "AirlineSeatReclineExtra",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.35f, 5.64f)
                curveToRelative(-0.9f, -0.64f, -1.12f, -1.88f, -0.49f, -2.79f)
                curveToRelative(0.63f, -0.9f, 1.88f, -1.12f, 2.79f, -0.49f)
                curveToRelative(0.9f, 0.64f, 1.12f, 1.88f, 0.49f, 2.79f)
                curveToRelative(-0.64f, 0.9f, -1.88f, 1.12f, -2.79f, 0.49f)
                close()
                moveTo(16f, 19f)
                horizontalLineTo(8.93f)
                curveToRelative(-1.48f, 0f, -2.74f, -1.08f, -2.96f, -2.54f)
                lineTo(4f, 7f)
                horizontalLineTo(2f)
                lineToRelative(1.99f, 9.76f)
                arcTo(5.01f, 5.01f, 0f, false, false, 8.94f, 21f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0.23f, -4f)
                horizontalLineToRelative(-4.88f)
                lineToRelative(-1.03f, -4.1f)
                curveToRelative(1.58f, 0.89f, 3.28f, 1.54f, 5.15f, 1.22f)
                verticalLineTo(9.99f)
                curveToRelative(-1.63f, 0.31f, -3.44f, -0.27f, -4.69f, -1.25f)
                lineTo(9.14f, 7.47f)
                curveToRelative(-0.23f, -0.18f, -0.49f, -0.3f, -0.76f, -0.38f)
                arcToRelative(2.21f, 2.21f, 0f, false, false, -0.99f, -0.06f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(2.268f, 2.268f, 0f, false, false, -1.84f, 2.61f)
                lineToRelative(1.35f, 5.92f)
                arcTo(3.008f, 3.008f, 0f, false, false, 9.83f, 18f)
                horizontalLineToRelative(6.85f)
                lineToRelative(3.82f, 3f)
                lineToRelative(1.5f, -1.5f)
                lineToRelative(-5.77f, -4.5f)
                close()
            }
        }.build()
        return _AirlineSeatReclineExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatReclineExtra: ImageVector? = null
