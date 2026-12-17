package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ElectricBike: ImageVector
    get() {
        if (_ElectricBike != null) {
            return _ElectricBike!!
        }
        _ElectricBike = ImageVector.Builder(
            name = "ElectricBike",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 7f)
                horizontalLineToRelative(-0.82f)
                lineToRelative(-1.7f, -4.68f)
                arcTo(2.008f, 2.008f, 0f, false, false, 14.6f, 1f)
                horizontalLineTo(13f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1.6f)
                lineToRelative(1.46f, 4f)
                horizontalLineToRelative(-4.81f)
                lineToRelative(-0.36f, -1f)
                horizontalLineToRelative(0.09f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(0.75f)
                lineToRelative(1.82f, 5f)
                horizontalLineTo(9.9f)
                curveToRelative(-0.44f, -2.23f, -2.31f, -3.88f, -4.65f, -3.99f)
                curveTo(2.45f, 6.87f, 0f, 9.2f, 0f, 12f)
                curveToRelative(0f, 2.8f, 2.2f, 5f, 5f, 5f)
                curveToRelative(2.46f, 0f, 4.45f, -1.69f, 4.9f, -4f)
                horizontalLineToRelative(4.2f)
                curveToRelative(0.44f, 2.23f, 2.31f, 3.88f, 4.65f, 3.99f)
                curveToRelative(2.8f, 0.13f, 5.25f, -2.19f, 5.25f, -5f)
                curveTo(24f, 9.2f, 21.8f, 7f, 19f, 7f)
                close()
                moveTo(6f, 13f)
                horizontalLineToRelative(1.82f)
                curveToRelative(-0.42f, 1.23f, -1.6f, 2.08f, -3.02f, 1.99f)
                curveToRelative(-1.49f, -0.09f, -2.73f, -1.35f, -2.8f, -2.85f)
                curveTo(1.93f, 10.39f, 3.27f, 9f, 5f, 9f)
                curveToRelative(1.33f, 0f, 2.42f, 0.83f, 2.82f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(8.1f, -2f)
                horizontalLineToRelative(-1.4f)
                lineToRelative(-0.73f, -2f)
                horizontalLineTo(15f)
                curveToRelative(-0.44f, 0.58f, -0.76f, 1.25f, -0.9f, 2f)
                close()
                moveToRelative(4.78f, 4f)
                curveToRelative(-1.54f, -0.06f, -2.84f, -1.37f, -2.88f, -2.92f)
                curveToRelative(-0.02f, -0.96f, 0.39f, -1.8f, 1.05f, -2.36f)
                lineToRelative(0.62f, 1.7f)
                curveToRelative(0.19f, 0.52f, 0.76f, 0.79f, 1.28f, 0.6f)
                curveToRelative(0.52f, -0.19f, 0.79f, -0.76f, 0.6f, -1.28f)
                lineToRelative(-0.63f, -1.73f)
                lineToRelative(0.01f, -0.01f)
                arcTo(2.969f, 2.969f, 0f, false, true, 22f, 12f)
                curveToRelative(0f, 1.72f, -1.38f, 3.06f, -3.12f, 3f)
                close()
                moveTo(11f, 20f)
                horizontalLineTo(7f)
                lineToRelative(6f, 3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                lineToRelative(-6f, -3f)
                close()
            }
        }.build()
        return _ElectricBike!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricBike: ImageVector? = null
