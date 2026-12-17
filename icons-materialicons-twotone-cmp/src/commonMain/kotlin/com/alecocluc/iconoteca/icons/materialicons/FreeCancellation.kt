package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FreeCancellation: ImageVector
    get() {
        if (_FreeCancellation != null) {
            return _FreeCancellation!!
        }
        _FreeCancellation = ImageVector.Builder(
            name = "FreeCancellation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.21f, 20f)
                horizontalLineTo(5f)
                verticalLineTo(10f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(4.38f)
                lineToRelative(2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                curveToRelative(-1.11f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(3f, 20f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(8.21f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                close()
                moveToRelative(11.54f, 16.5f)
                lineTo(13f, 18.96f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.24f, -4.24f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-5.64f, 5.66f)
                close()
                moveTo(10.41f, 14f)
                lineTo(12f, 15.59f)
                lineTo(10.59f, 17f)
                lineTo(9f, 15.41f)
                lineTo(7.41f, 17f)
                lineTo(6f, 15.59f)
                lineTo(7.59f, 14f)
                lineTo(6f, 12.41f)
                lineTo(7.41f, 11f)
                lineTo(9f, 12.59f)
                lineTo(10.59f, 11f)
                lineTo(12f, 12.41f)
                lineTo(10.41f, 14f)
                close()
            }
        }.build()
        return _FreeCancellation!!
    }

@Suppress("ObjectPropertyName")
private var _FreeCancellation: ImageVector? = null
