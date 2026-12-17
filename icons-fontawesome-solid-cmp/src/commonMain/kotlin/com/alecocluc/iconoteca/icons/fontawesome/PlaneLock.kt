package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaneLock: ImageVector
    get() {
        if (_PlaneLock != null) {
            return _PlaneLock!!
        }
        _PlaneLock = ImageVector.Builder(
            name = "PlaneLock",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 24f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                reflectiveCurveToRelative(56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 127.3f)
                lineToRelative(82.1f, 75.2f)
                curveTo(409.7f, 248.1f, 400f, 274.9f, 400f, 304f)
                lineToRelative(0f, 24.4f)
                curveToRelative(-7.3f, 6.6f, -13.6f, 14.2f, -18.7f, 22.7f)
                lineToRelative(-37.3f, -12.4f)
                lineToRelative(0f, 99.7f)
                lineToRelative(24f, 19.2f)
                lineToRelative(0f, 38.3f)
                curveToRelative(0f, 13.5f, 2.8f, 26.4f, 7.8f, 38.1f)
                lineTo(288f, 512f)
                lineTo(179.9f, 539f)
                curveToRelative(-10.1f, 2.5f, -19.9f, -5.1f, -19.9f, -15.5f)
                lineToRelative(0f, -19.8f)
                curveToRelative(0f, -4.9f, 2.2f, -9.5f, 6f, -12.5f)
                lineToRelative(66f, -52.8f)
                lineToRelative(0f, -99.7f)
                lineToRelative(-162.9f, 54.3f)
                curveTo(58.7f, 396.4f, 48f, 388.7f, 48f, 377.8f)
                lineToRelative(0f, -43.7f)
                curveToRelative(0f, -9f, 3.8f, -17.5f, 10.4f, -23.6f)
                lineTo(232f, 151.3f)
                lineTo(232f, 24f)
                close()
                moveTo(560f, 304.1f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 47.9f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -47.9f)
                close()
                moveTo(416f, 400f)
                curveToRelative(0f, -20.9f, 13.4f, -38.7f, 32f, -45.3f)
                lineToRelative(0f, -50.6f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 50.6f)
                curveToRelative(18.6f, 6.6f, 32f, 24.4f, 32f, 45.3f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-128f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                close()
            }
        }.build()
        return _PlaneLock!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneLock: ImageVector? = null
