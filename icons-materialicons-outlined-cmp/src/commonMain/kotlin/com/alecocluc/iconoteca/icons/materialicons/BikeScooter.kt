package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.BikeScooter: ImageVector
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
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.87f)
                lineToRelative(1.42f, 6.25f)
                horizontalLineToRelative(-0.01f)
                arcTo(6.008f, 6.008f, 0f, false, false, 4.09f, 17f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                close()
                moveToRelative(9f, -6f)
                horizontalLineToRelative(-0.82f)
                lineToRelative(-1.35f, -3.69f)
                arcTo(1.976f, 1.976f, 0f, false, false, 14.96f, 3f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.96f)
                lineToRelative(1.1f, 3f)
                horizontalLineTo(10.4f)
                lineToRelative(0.46f, 2f)
                horizontalLineTo(15f)
                curveToRelative(-0.43f, 0.58f, -0.75f, 1.25f, -0.9f, 2f)
                horizontalLineToRelative(-2.79f)
                lineToRelative(0.46f, 2f)
                horizontalLineToRelative(2.33f)
                curveToRelative(0.44f, 2.23f, 2.31f, 3.88f, 4.65f, 3.99f)
                curveToRelative(2.8f, 0.13f, 5.25f, -2.19f, 5.25f, -5f)
                curveTo(24f, 10.2f, 21.8f, 8f, 19f, 8f)
                close()
                moveToRelative(0f, 8f)
                curveToRelative(-1.68f, 0f, -3f, -1.32f, -3f, -3f)
                curveToRelative(0f, -0.93f, 0.41f, -1.73f, 1.05f, -2.28f)
                lineToRelative(0.96f, 2.64f)
                lineToRelative(1.88f, -0.68f)
                lineToRelative(-0.97f, -2.67f)
                curveToRelative(0.03f, 0f, 0.06f, -0.01f, 0.09f, -0.01f)
                curveToRelative(1.68f, 0f, 3f, 1.32f, 3f, 3f)
                reflectiveCurveToRelative(-1.33f, 3f, -3.01f, 3f)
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
