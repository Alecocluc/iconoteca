package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HeadsetOff: ImageVector
    get() {
        if (_HeadsetOff != null) {
            return _HeadsetOff!!
        }
        _HeadsetOff = ImageVector.Builder(
            name = "HeadsetOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(3.87f, 0f, 7f, 3.13f, 7f, 7f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.6f, 0f, -1.13f, 0.27f, -1.49f, 0.68f)
                lineTo(21f, 18.17f)
                verticalLineTo(11f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                curveToRelative(-2.02f, 0f, -3.88f, 0.67f, -5.38f, 1.8f)
                lineToRelative(1.43f, 1.43f)
                arcTo(6.878f, 6.878f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(9.19f, 17.19f)
                lineTo(2.81f, 2.81f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveTo(1f, 3.2f, 1f, 3.83f, 1.39f, 4.22f)
                lineToRelative(2.63f, 2.63f)
                arcTo(8.909f, 8.909f, 0f, false, false, 3f, 11f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.94f, 0.19f, -1.83f, 0.52f, -2.65f)
                lineTo(15f, 17.83f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.17f)
                lineToRelative(1f, 1f)
                horizontalLineTo(13f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.36f, 0f, 0.68f, -0.1f, 0.97f, -0.26f)
                curveToRelative(0.38f, 0.23f, 0.89f, 0.2f, 1.22f, -0.13f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                close()
            }
        }.build()
        return _HeadsetOff!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetOff: ImageVector? = null
