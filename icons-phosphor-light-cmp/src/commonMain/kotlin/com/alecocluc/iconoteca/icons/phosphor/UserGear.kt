package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserGear: ImageVector
    get() {
        if (_UserGear != null) {
            return _UserGear!!
        }
        _UserGear = ImageVector.Builder(
            name = "UserGear",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(139f, 158.25f)
                arcToRelative(66f, 66f, 0f, true, false, -62f, 0f)
                curveToRelative(-22f, 6.23f, -41.88f, 19.16f, -57.61f, 37.89f)
                arcToRelative(6f, 6f, 0f, false, false, 9.18f, 7.72f)
                curveTo(49.1f, 179.44f, 77.31f, 166f, 108f, 166f)
                reflectiveCurveToRelative(58.9f, 13.44f, 79.41f, 37.86f)
                arcToRelative(6f, 6f, 0f, true, false, 9.18f, -7.72f)
                curveTo(180.86f, 177.41f, 161f, 164.48f, 139f, 158.25f)
                close()
                moveTo(54f, 100f)
                arcToRelative(54f, 54f, 0f, true, true, 54f, 54f)
                arcTo(54.06f, 54.06f, 0f, false, true, 54f, 100f)
                close()
                moveToRelative(189.25f, 44.8f)
                lineToRelative(-5.92f, -3.41f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -10.78f)
                lineToRelative(5.92f, -3.41f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -10.4f)
                lineToRelative(-5.93f, 3.43f)
                arcToRelative(22f, 22f, 0f, false, false, -9.32f, -5.39f)
                verticalLineTo(108f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(6.84f)
                arcToRelative(22f, 22f, 0f, false, false, -9.32f, 5.39f)
                lineToRelative(-5.93f, -3.43f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 10.4f)
                lineToRelative(5.92f, 3.41f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, 10.78f)
                lineToRelative(-5.92f, 3.41f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 10.4f)
                lineToRelative(5.93f, -3.43f)
                arcToRelative(22f, 22f, 0f, false, false, 9.32f, 5.39f)
                verticalLineTo(164f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-6.84f)
                arcToRelative(22f, 22f, 0f, false, false, 9.32f, -5.39f)
                lineToRelative(5.93f, 3.43f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -10.4f)
                close()
                moveTo(216f, 146f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 216f, 146f)
                close()
            }
        }.build()
        return _UserGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserGear: ImageVector? = null
