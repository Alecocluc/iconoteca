package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WatchOff: ImageVector
    get() {
        if (_WatchOff != null) {
            return _WatchOff!!
        }
        _WatchOff = ImageVector.Builder(
            name = "WatchOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                curveToRelative(0f, 0.64f, -0.13f, 1.25f, -0.35f, 1.82f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(6.963f, 6.963f, 0f, false, false, -1.79f, -8.79f)
                lineToRelative(-0.93f, -3.1f)
                arcTo(2.004f, 2.004f, 0f, false, false, 13.51f, 2f)
                horizontalLineToRelative(-3.02f)
                curveToRelative(-0.89f, 0f, -1.66f, 0.58f, -1.92f, 1.42f)
                lineToRelative(-0.53f, 1.79f)
                lineToRelative(2.14f, 2.14f)
                curveTo(10.75f, 7.13f, 11.36f, 7f, 12f, 7f)
                close()
                moveTo(2.1f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(3.75f, 3.75f)
                curveTo(5.31f, 9.67f, 5f, 10.8f, 5f, 12f)
                curveToRelative(0f, 2.22f, 1.03f, 4.19f, 2.64f, 5.47f)
                lineToRelative(0.93f, 3.1f)
                curveToRelative(0.26f, 0.85f, 1.03f, 1.43f, 1.92f, 1.43f)
                horizontalLineToRelative(3.02f)
                curveToRelative(0.88f, 0f, 1.66f, -0.58f, 1.92f, -1.43f)
                lineToRelative(0.53f, -1.78f)
                lineToRelative(3.11f, 3.11f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
                moveTo(12f, 17f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                curveToRelative(0f, -0.64f, 0.13f, -1.25f, 0.35f, -1.82f)
                lineToRelative(6.47f, 6.47f)
                curveToRelative(-0.57f, 0.22f, -1.18f, 0.35f, -1.82f, 0.35f)
                close()
            }
        }.build()
        return _WatchOff!!
    }

@Suppress("ObjectPropertyName")
private var _WatchOff: ImageVector? = null
