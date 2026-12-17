package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.WatchOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(13.89f, 5.27f)
                lineTo(13.51f, 4f)
                horizontalLineToRelative(-3.02f)
                lineToRelative(-0.38f, 1.27f)
                curveToRelative(1.82f, -0.51f, 3.23f, -0.16f, 3.78f, 0f)
                close()
                moveToRelative(-3.78f, 13.46f)
                lineToRelative(0.38f, 1.27f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.38f, -1.27f)
                curveToRelative(-1.82f, 0.51f, -3.23f, 0.16f, -3.78f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                curveToRelative(0f, 0.64f, -0.13f, 1.25f, -0.35f, 1.82f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(6.963f, 6.963f, 0f, false, false, -1.79f, -8.79f)
                lineTo(15f, 2f)
                horizontalLineTo(9f)
                lineToRelative(-0.96f, 3.21f)
                lineToRelative(2.14f, 2.14f)
                curveTo(10.75f, 7.13f, 11.36f, 7f, 12f, 7f)
                close()
                moveToRelative(-1.51f, -3f)
                horizontalLineToRelative(3.02f)
                lineToRelative(0.38f, 1.27f)
                curveToRelative(-0.55f, -0.16f, -1.97f, -0.51f, -3.78f, 0f)
                lineTo(10.49f, 4f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(4.46f, 4.46f)
                arcToRelative(6.963f, 6.963f, 0f, false, false, 1.79f, 8.79f)
                lineTo(9f, 22f)
                horizontalLineToRelative(6f)
                lineToRelative(0.96f, -3.21f)
                lineToRelative(3.82f, 3.82f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(13.51f, 20f)
                horizontalLineToRelative(-3.02f)
                lineToRelative(-0.38f, -1.27f)
                curveToRelative(0.55f, 0.15f, 1.97f, 0.51f, 3.78f, 0f)
                lineTo(13.51f, 20f)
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
