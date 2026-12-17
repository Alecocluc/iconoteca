package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Fort: ImageVector
    get() {
        if (_Fort != null) {
            return _Fort!!
        }
        _Fort = ImageVector.Builder(
            name = "Fort",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 8.17f)
                lineTo(20.17f, 7f)
                horizontalLineToRelative(-4.34f)
                lineTo(17f, 8.17f)
                verticalLineTo(12f)
                horizontalLineTo(7f)
                verticalLineTo(8.17f)
                lineTo(8.17f, 7f)
                horizontalLineTo(3.83f)
                lineTo(5f, 8.17f)
                verticalLineToRelative(7.66f)
                lineToRelative(-2f, 2f)
                verticalLineTo(19f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(8.17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 7f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                verticalLineTo(9f)
                lineToRelative(2f, -2f)
                verticalLineTo(3f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineTo(3f)
                horizontalLineTo(1f)
                verticalLineToRelative(4f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(6f)
                lineToRelative(-2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-4f)
                lineToRelative(-2f, -2f)
                verticalLineTo(9f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(-2f, 12f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.17f)
                lineToRelative(2f, -2f)
                verticalLineTo(8.17f)
                lineTo(3.83f, 7f)
                horizontalLineToRelative(4.34f)
                lineTo(7f, 8.17f)
                verticalLineTo(12f)
                horizontalLineToRelative(10f)
                verticalLineTo(8.17f)
                lineTo(15.83f, 7f)
                horizontalLineToRelative(4.34f)
                lineTo(19f, 8.17f)
                verticalLineToRelative(7.66f)
                lineToRelative(2f, 2f)
                verticalLineTo(19f)
                close()
            }
        }.build()
        return _Fort!!
    }

@Suppress("ObjectPropertyName")
private var _Fort: ImageVector? = null
