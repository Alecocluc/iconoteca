package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MarkEmailRead: ImageVector
    get() {
        if (_MarkEmailRead != null) {
            return _MarkEmailRead!!
        }
        _MarkEmailRead = ImageVector.Builder(
            name = "MarkEmailRead",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 8f)
                verticalLineToRelative(4.08f)
                curveToRelative(-0.33f, -0.05f, -0.66f, -0.08f, -1f, -0.08f)
                curveToRelative(-3.53f, 0f, -6.43f, 2.61f, -6.92f, 6f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                lineToRelative(8f, 5f)
                lineToRelative(8f, -5f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineTo(4f)
                lineToRelative(8f, 5f)
                lineToRelative(8f, -5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.08f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                lineToRelative(8f, 5f)
                lineToRelative(8f, -5f)
                verticalLineToRelative(4.08f)
                curveToRelative(0.71f, 0.1f, 1.38f, 0.31f, 2f, 0.6f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8.08f)
                curveToRelative(-0.05f, -0.33f, -0.08f, -0.66f, -0.08f, -1f)
                reflectiveCurveToRelative(0.03f, -0.67f, 0.08f, -1f)
                close()
                moveTo(20f, 6f)
                lineToRelative(-8f, 5f)
                lineToRelative(-8f, -5f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(-2.66f, 16f)
                lineToRelative(-3.54f, -3.54f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.24f, -4.24f)
                lineTo(23f, 16.34f)
                lineTo(17.34f, 22f)
                close()
            }
        }.build()
        return _MarkEmailRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkEmailRead: ImageVector? = null
