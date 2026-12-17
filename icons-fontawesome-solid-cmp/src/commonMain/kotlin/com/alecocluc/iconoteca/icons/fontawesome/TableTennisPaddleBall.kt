package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TableTennisPaddleBall: ImageVector
    get() {
        if (_TableTennisPaddleBall != null) {
            return _TableTennisPaddleBall!!
        }
        _TableTennisPaddleBall = ImageVector.Builder(
            name = "TableTennisPaddleBall",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(97f, 127f)
                lineToRelative(67.4f, -67.4f)
                curveToRelative(38.2f, -38.2f, 90f, -59.6f, 144f, -59.6f)
                curveToRelative(112.5f, 0f, 203.7f, 91.2f, 203.7f, 203.6f)
                curveToRelative(0f, 46.4f, -15.8f, 91.1f, -44.5f, 127f)
                curveToRelative(-23.6f, -16.8f, -52.4f, -26.7f, -83.5f, -26.7f)
                curveToRelative(-31.1f, 0f, -59.9f, 9.9f, -83.4f, 26.6f)
                lineTo(97f, 127f)
                close()
                moveTo(240f, 448f)
                curveToRelative(0f, 9.7f, 1f, 19.1f, 2.8f, 28.2f)
                curveToRelative(-19.8f, -5.2f, -38f, -15.5f, -52.7f, -30.2f)
                curveToRelative(-12.2f, -12.2f, -31.9f, -12.2f, -44.1f, 0f)
                lineTo(96.6f, 495.4f)
                curveToRelative(-10.6f, 10.6f, -25f, 16.6f, -40f, 16.6f)
                curveToRelative(-31.2f, 0f, -56.6f, -25.3f, -56.6f, -56.6f)
                curveToRelative(0f, -15f, 6f, -29.4f, 16.6f, -40f)
                lineToRelative(49.4f, -49.4f)
                curveToRelative(12.2f, -12.2f, 12.2f, -31.9f, 0f, -44.1f)
                curveToRelative(-21.7f, -21.7f, -33.9f, -51.2f, -33.9f, -81.9f)
                curveToRelative(0f, -29.4f, 11.1f, -57.6f, 31.1f, -79f)
                lineTo(266.6f, 364.6f)
                curveTo(249.9f, 388.1f, 240f, 416.9f, 240f, 448f)
                close()
                moveToRelative(144f, -96f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
            }
        }.build()
        return _TableTennisPaddleBall!!
    }

@Suppress("ObjectPropertyName")
private var _TableTennisPaddleBall: ImageVector? = null
