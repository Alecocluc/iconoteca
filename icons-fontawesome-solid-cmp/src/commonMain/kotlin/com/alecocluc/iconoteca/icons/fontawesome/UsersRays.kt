package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UsersRays: ImageVector
    get() {
        if (_UsersRays != null) {
            return _UsersRays!!
        }
        _UsersRays = ImageVector.Builder(
            name = "UsersRays",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(31f, -33f)
                curveTo(21.7f, -23.6f, 21.7f, -8.4f, 31f, 1f)
                lineTo(87f, 57f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(65f, -33f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                close()
                moveTo(609f, -33f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                lineTo(519f, 23f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineTo(609f, 1f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                close()
                moveTo(65f, 545f)
                lineToRelative(56f, -56f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineTo(31f, 511f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                close()
                moveToRelative(544f, 0f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-56f, -56f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(56f, 56f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                close()
                moveTo(320f, 208f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, -128f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, 128f)
                close()
                moveToRelative(0f, 32f)
                curveToRelative(-61.9f, 0f, -112f, 50.1f, -112f, 112f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(176f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                close()
                moveToRelative(216f, -80f)
                arcToRelative(56f, 56f, 0f, true, false, -112f, 0f)
                arcToRelative(56f, 56f, 0f, true, false, 112f, 0f)
                close()
                moveTo(451.2f, 260.4f)
                curveTo(469.4f, 286.3f, 480f, 317.9f, 480f, 352f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 8.4f, -1.4f, 16.5f, -4.1f, 24f)
                lineToRelative(78.8f, 0f)
                curveToRelative(11.8f, 0f, 21.3f, -9.6f, 21.3f, -21.3f)
                lineToRelative(0f, -10.7f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                curveToRelative(-10f, 0f, -19.7f, 1.5f, -28.8f, 4.4f)
                close()
                moveToRelative(-262.4f, 0f)
                curveToRelative(-9.1f, -2.9f, -18.8f, -4.4f, -28.8f, -4.4f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                lineToRelative(0f, 10.7f)
                curveToRelative(0f, 11.8f, 9.6f, 21.3f, 21.3f, 21.3f)
                lineToRelative(78.8f, 0f)
                curveToRelative(-2.7f, -7.5f, -4.1f, -15.6f, -4.1f, -24f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -34.1f, 10.6f, -65.7f, 28.8f, -91.6f)
                close()
                moveTo(216f, 160f)
                arcToRelative(56f, 56f, 0f, true, false, -112f, 0f)
                arcToRelative(56f, 56f, 0f, true, false, 112f, 0f)
                close()
            }
        }.build()
        return _UsersRays!!
    }

@Suppress("ObjectPropertyName")
private var _UsersRays: ImageVector? = null
