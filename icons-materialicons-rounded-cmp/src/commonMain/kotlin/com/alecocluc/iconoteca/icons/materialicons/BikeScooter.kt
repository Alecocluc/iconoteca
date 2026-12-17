package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BikeScooter: ImageVector
    get() {
        if (_BikeScooter != null) {
            return _BikeScooter!!
        }
        _BikeScooter = ImageVector.Builder(
            name = "BikeScooter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 14f)
                horizontalLineToRelative(0.74f)
                lineTo(8.82f, 5.56f)
                arcTo(2.009f, 2.009f, 0f, false, false, 6.87f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.87f)
                lineToRelative(1.42f, 6.25f)
                horizontalLineToRelative(-0.01f)
                arcTo(6.008f, 6.008f, 0f, false, false, 4.09f, 17f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                close()
                moveToRelative(8.75f, -6f)
                horizontalLineToRelative(-0.56f)
                lineToRelative(-1.35f, -3.69f)
                arcTo(1.999f, 1.999f, 0f, false, false, 14.96f, 3f)
                horizontalLineTo(12f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.96f)
                lineToRelative(1.1f, 3f)
                horizontalLineTo(10.4f)
                lineToRelative(0.46f, 2f)
                horizontalLineTo(15f)
                curveToRelative(-0.43f, 0.58f, -0.75f, 1.25f, -0.9f, 2f)
                horizontalLineToRelative(-2.79f)
                lineToRelative(0.46f, 2f)
                horizontalLineToRelative(2.33f)
                curveToRelative(0.44f, 2.23f, 2.31f, 3.88f, 4.65f, 3.99f)
                curveToRelative(3.16f, 0.15f, 5.88f, -2.83f, 5.12f, -6.1f)
                curveTo(23.34f, 9.57f, 21.13f, 8f, 18.75f, 8f)
                close()
                moveToRelative(0.13f, 8f)
                curveToRelative(-1.54f, -0.06f, -2.84f, -1.37f, -2.88f, -2.92f)
                curveToRelative(-0.02f, -0.96f, 0.39f, -1.8f, 1.05f, -2.36f)
                lineToRelative(0.62f, 1.7f)
                curveToRelative(0.19f, 0.52f, 0.76f, 0.79f, 1.28f, 0.6f)
                curveToRelative(0.52f, -0.19f, 0.79f, -0.76f, 0.6f, -1.28f)
                lineToRelative(-0.63f, -1.73f)
                lineToRelative(0.01f, -0.01f)
                arcTo(2.969f, 2.969f, 0f, false, true, 22f, 13f)
                curveToRelative(0f, 1.72f, -1.38f, 3.06f, -3.12f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 15f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _BikeScooter!!
    }

@Suppress("ObjectPropertyName")
private var _BikeScooter: ImageVector? = null
