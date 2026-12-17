package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HeadsetOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                close()
                moveToRelative(11.83f, 0f)
                lineTo(19f, 16.17f)
                verticalLineTo(14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(3.87f, 0f, 7f, 3.13f, 7f, 7f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(0.17f)
                lineTo(16.83f, 14f)
                horizontalLineTo(19f)
                verticalLineToRelative(2.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(11f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                curveToRelative(-2.02f, 0f, -3.88f, 0.67f, -5.38f, 1.8f)
                lineToRelative(1.43f, 1.43f)
                arcTo(6.878f, 6.878f, 0f, false, true, 12f, 4f)
                close()
                moveTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineToRelative(3.33f, 3.33f)
                arcTo(8.98f, 8.98f, 0f, false, false, 3f, 11f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-8f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.94f, 0.19f, -1.83f, 0.52f, -2.65f)
                lineTo(15f, 17.83f)
                verticalLineTo(20f)
                horizontalLineToRelative(2.17f)
                lineToRelative(1f, 1f)
                horizontalLineTo(12f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                curveToRelative(0.34f, 0f, 0.65f, -0.09f, 0.93f, -0.24f)
                lineToRelative(0.55f, 0.55f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.1f, 2.1f)
                close()
                moveTo(7f, 14f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _HeadsetOff!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetOff: ImageVector? = null
