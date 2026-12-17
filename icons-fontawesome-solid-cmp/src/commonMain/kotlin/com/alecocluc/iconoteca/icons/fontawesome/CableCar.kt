package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CableCar: ImageVector
    get() {
        if (_CableCar != null) {
            return _CableCar!!
        }
        _CableCar = ImageVector.Builder(
            name = "CableCar",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, -32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveTo(160f, 24f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(32f, 288f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(136f, 0f)
                lineToRelative(0f, -96.2f)
                lineToRelative(-193.4f, 55.3f)
                curveToRelative(-12.7f, 3.6f, -26f, -3.7f, -29.7f, -16.5f)
                reflectiveCurveToRelative(3.7f, -26f, 16.5f, -29.7f)
                lineToRelative(224f, -64f)
                lineToRelative(0f, 0f)
                lineToRelative(224f, -64f)
                curveToRelative(12.7f, -3.6f, 26f, 3.7f, 29.7f, 16.5f)
                reflectiveCurveToRelative(-3.7f, 26f, -16.5f, 29.7f)
                lineToRelative(-206.6f, 59f)
                lineToRelative(0f, 109.9f)
                lineToRelative(136f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(96f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -160f)
                close()
                moveToRelative(80f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(56f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-56f, 0f)
                close()
                moveToRelative(184f, 96f)
                lineToRelative(0f, -96f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(80f, 0f)
                close()
                moveToRelative(48f, 0f)
                lineToRelative(56f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-56f, 0f)
                lineToRelative(0f, 96f)
                close()
            }
        }.build()
        return _CableCar!!
    }

@Suppress("ObjectPropertyName")
private var _CableCar: ImageVector? = null
