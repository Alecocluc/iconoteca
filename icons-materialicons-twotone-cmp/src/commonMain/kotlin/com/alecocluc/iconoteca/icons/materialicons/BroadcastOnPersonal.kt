package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BroadcastOnPersonal: ImageVector
    get() {
        if (_BroadcastOnPersonal != null) {
            return _BroadcastOnPersonal!!
        }
        _BroadcastOnPersonal = ImageVector.Builder(
            name = "BroadcastOnPersonal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 10f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(5.59f)
                curveToRelative(-0.38f, -0.93f, -0.59f, -1.94f, -0.59f, -3f)
                curveToRelative(0f, -3.39f, 2.11f, -6.27f, 5.08f, -7.44f)
                lineTo(10f, 5.5f)
                lineTo(4f, 10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 19f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                lineToRelative(4.08f, 3.06f)
                curveToRelative(0.81f, -0.32f, 1.69f, -0.51f, 2.61f, -0.54f)
                lineTo(10f, 3f)
                lineTo(2f, 9f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(8.76f)
                curveToRelative(-0.48f, -0.6f, -0.88f, -1.27f, -1.17f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(13f, -4.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                curveToRelative(0f, 0.4f, 0.2f, 0.75f, 0.5f, 0.97f)
                verticalLineTo(22f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-5.03f)
                curveToRelative(0.3f, -0.23f, 0.5f, -0.57f, 0.5f, -0.97f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 12f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                curveToRelative(0f, 1.1f, 0.45f, 2.1f, 1.17f, 2.83f)
                lineToRelative(1.06f, -1.06f)
                arcTo(2.5f, 2.5f, 0f, true, true, 19.5f, 16f)
                curveToRelative(0f, 0.69f, -0.28f, 1.31f, -0.73f, 1.76f)
                lineToRelative(1.06f, 1.06f)
                curveTo(20.55f, 18.1f, 21f, 17.1f, 21f, 16f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 9.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -6.5f, 6.5f)
                curveToRelative(0f, 1.79f, 0.73f, 3.42f, 1.9f, 4.6f)
                lineToRelative(1.06f, -1.06f)
                curveTo(12.56f, 18.63f, 12f, 17.38f, 12f, 16f)
                curveToRelative(0f, -2.76f, 2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                curveToRelative(0f, 1.37f, -0.56f, 2.62f, -1.46f, 3.52f)
                lineToRelative(1.07f, 1.06f)
                arcTo(6.5f, 6.5f, 0f, false, false, 17f, 9.5f)
                close()
            }
        }.build()
        return _BroadcastOnPersonal!!
    }

@Suppress("ObjectPropertyName")
private var _BroadcastOnPersonal: ImageVector? = null
