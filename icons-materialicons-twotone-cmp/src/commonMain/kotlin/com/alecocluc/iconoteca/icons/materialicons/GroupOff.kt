package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.GroupOff: ImageVector
    get() {
        if (_GroupOff != null) {
            return _GroupOff!!
        }
        _GroupOff = ImageVector.Builder(
            name = "GroupOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10.99f, 8.16f)
                curveToRelative(0.01f, -0.05f, 0.01f, -0.1f, 0.01f, -0.16f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                curveToRelative(-0.06f, 0f, -0.11f, 0f, -0.16f, 0.01f)
                lineToRelative(2.15f, 2.15f)
                close()
                moveTo(9f, 15f)
                curveToRelative(-2.7f, 0f, -5.8f, 1.29f, -6f, 2.01f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.17f)
                lineToRelative(-2.11f, -2.11f)
                curveTo(11.76f, 15.31f, 10.33f, 15f, 9f, 15f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 8f)
                curveToRelative(0f, -1.42f, -0.5f, -2.73f, -1.33f, -3.76f)
                curveToRelative(0.42f, -0.14f, 0.86f, -0.24f, 1.33f, -0.24f)
                curveToRelative(2.21f, 0f, 4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                horizontalLineToRelative(-0.18f)
                lineToRelative(-0.77f, -0.77f)
                curveToRelative(0.6f, -0.94f, 0.95f, -2.05f, 0.95f, -3.23f)
                close()
                moveToRelative(7.83f, 12f)
                horizontalLineTo(23f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.18f, -3.58f, -3.47f, -6.34f, -3.87f)
                curveToRelative(1.1f, 0.75f, 1.95f, 1.71f, 2.23f, 2.94f)
                lineTo(22.83f, 20f)
                close()
                moveTo(9f, 6f)
                curveToRelative(-0.06f, 0f, -0.11f, 0f, -0.16f, 0.01f)
                lineToRelative(-1.6f, -1.6f)
                arcToRelative(3.996f, 3.996f, 0f, false, true, 5.35f, 5.35f)
                lineToRelative(-1.6f, -1.6f)
                curveToRelative(0.01f, -0.05f, 0.01f, -0.1f, 0.01f, -0.16f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0.17f, 6f)
                horizontalLineTo(9f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                verticalLineToRelative(-0.17f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(17f, 19.83f)
                verticalLineTo(20f)
                horizontalLineTo(1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.66f, 5.33f, -4f, 8f, -4f)
                curveToRelative(0.37f, 0f, 0.8f, 0.03f, 1.25f, 0.08f)
                lineTo(9.17f, 12f)
                close()
                moveTo(9f, 15f)
                curveToRelative(-2.7f, 0f, -5.8f, 1.29f, -6f, 2.01f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.17f)
                lineToRelative(-2.11f, -2.11f)
                curveTo(11.76f, 15.31f, 10.33f, 15f, 9f, 15f)
                close()
            }
        }.build()
        return _GroupOff!!
    }

@Suppress("ObjectPropertyName")
private var _GroupOff: ImageVector? = null
