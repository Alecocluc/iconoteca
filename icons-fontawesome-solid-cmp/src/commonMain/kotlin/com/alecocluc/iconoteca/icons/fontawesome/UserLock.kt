package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserLock: ImageVector
    get() {
        if (_UserLock != null) {
            return _UserLock!!
        }
        _UserLock = ImageVector.Builder(
            name = "UserLock",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 8f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                close()
                moveTo(194.3f, 304f)
                lineToRelative(59.4f, 0f)
                curveToRelative(29.7f, 0f, 57.7f, 7.3f, 82.3f, 20.1f)
                lineToRelative(0f, 4.3f)
                curveToRelative(-19.6f, 17.6f, -32f, 43.1f, -32f, 71.5f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 5.5f, 0.5f, 10.9f, 1.3f, 16.1f)
                lineTo(45.7f, 512f)
                curveTo(29.3f, 512f, 16f, 498.7f, 16f, 482.3f)
                curveTo(16f, 383.8f, 95.8f, 304f, 194.3f, 304f)
                close()
                moveToRelative(301.7f, 0.1f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 47.9f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -47.9f)
                close()
                moveTo(352f, 400f)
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
        return _UserLock!!
    }

@Suppress("ObjectPropertyName")
private var _UserLock: ImageVector? = null
