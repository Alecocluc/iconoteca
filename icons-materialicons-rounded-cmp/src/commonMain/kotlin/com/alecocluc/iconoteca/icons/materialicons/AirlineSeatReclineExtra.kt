package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AirlineSeatReclineExtra: ImageVector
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
                moveTo(16f, 20f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(8.93f)
                curveToRelative(-1.48f, 0f, -2.74f, -1.08f, -2.96f, -2.54f)
                lineTo(4.16f, 7.78f)
                arcTo(0.976f, 0.976f, 0f, false, false, 3.2f, 7f)
                curveToRelative(-0.62f, 0f, -1.08f, 0.57f, -0.96f, 1.18f)
                lineToRelative(1.75f, 8.58f)
                arcTo(5.01f, 5.01f, 0f, false, false, 8.94f, 21f)
                horizontalLineTo(15f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(-0.46f, -5f)
                horizontalLineToRelative(-4.19f)
                lineToRelative(-1.03f, -4.1f)
                curveToRelative(1.28f, 0.72f, 2.63f, 1.28f, 4.1f, 1.3f)
                curveToRelative(0.58f, 0.01f, 1.05f, -0.49f, 1.05f, -1.07f)
                curveToRelative(0f, -0.59f, -0.49f, -1.04f, -1.08f, -1.06f)
                curveToRelative(-1.31f, -0.04f, -2.63f, -0.56f, -3.61f, -1.33f)
                lineTo(9.14f, 7.47f)
                curveToRelative(-0.23f, -0.18f, -0.49f, -0.3f, -0.76f, -0.38f)
                arcToRelative(2.21f, 2.21f, 0f, false, false, -0.99f, -0.06f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(2.268f, 2.268f, 0f, false, false, -1.84f, 2.61f)
                lineToRelative(1.35f, 5.92f)
                arcTo(3.008f, 3.008f, 0f, false, false, 9.83f, 18f)
                horizontalLineToRelative(6.85f)
                lineToRelative(3.09f, 2.42f)
                curveToRelative(0.42f, 0.33f, 1.02f, 0.29f, 1.39f, -0.08f)
                curveToRelative(0.45f, -0.45f, 0.4f, -1.18f, -0.1f, -1.57f)
                lineToRelative(-4.29f, -3.35f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, -1.23f, -0.42f)
                close()
            }
        }.build()
        return _AirlineSeatReclineExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatReclineExtra: ImageVector? = null
