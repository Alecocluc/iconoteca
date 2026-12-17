package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PedalBike: ImageVector
    get() {
        if (_PedalBike != null) {
            return _PedalBike!!
        }
        _PedalBike = ImageVector.Builder(
            name = "PedalBike",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.18f, 10f)
                lineToRelative(-1.7f, -4.68f)
                arcTo(2.008f, 2.008f, 0f, false, false, 14.6f, 4f)
                horizontalLineTo(12f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.6f)
                lineToRelative(1.46f, 4f)
                horizontalLineToRelative(-4.81f)
                lineToRelative(-0.36f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(7f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.75f)
                lineToRelative(1.82f, 5f)
                horizontalLineTo(9.9f)
                curveToRelative(-0.44f, -2.23f, -2.31f, -3.88f, -4.65f, -3.99f)
                curveTo(2.45f, 9.87f, 0f, 12.2f, 0f, 15f)
                curveToRelative(0f, 2.8f, 2.2f, 5f, 5f, 5f)
                curveToRelative(2.46f, 0f, 4.45f, -1.69f, 4.9f, -4f)
                horizontalLineToRelative(4.2f)
                curveToRelative(0.44f, 2.23f, 2.31f, 3.88f, 4.65f, 3.99f)
                curveToRelative(2.8f, 0.13f, 5.25f, -2.19f, 5.25f, -5f)
                curveToRelative(0f, -2.8f, -2.2f, -5f, -5f, -5f)
                horizontalLineToRelative(-0.82f)
                close()
                moveTo(7.82f, 16f)
                curveToRelative(-0.4f, 1.17f, -1.49f, 2f, -2.82f, 2f)
                curveToRelative(-1.68f, 0f, -3f, -1.32f, -3f, -3f)
                reflectiveCurveToRelative(1.32f, -3f, 3f, -3f)
                curveToRelative(1.33f, 0f, 2.42f, 0.83f, 2.82f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.82f)
                close()
                moveToRelative(6.28f, -2f)
                horizontalLineToRelative(-1.4f)
                lineToRelative(-0.73f, -2f)
                horizontalLineTo(15f)
                curveToRelative(-0.44f, 0.58f, -0.76f, 1.25f, -0.9f, 2f)
                close()
                moveToRelative(4.9f, 4f)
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
        }.build()
        return _PedalBike!!
    }

@Suppress("ObjectPropertyName")
private var _PedalBike: ImageVector? = null
