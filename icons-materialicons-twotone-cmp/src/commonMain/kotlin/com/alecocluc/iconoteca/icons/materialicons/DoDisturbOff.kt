package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DoDisturbOff: ImageVector
    get() {
        if (_DoDisturbOff != null) {
            return _DoDisturbOff!!
        }
        _DoDisturbOff = ImageVector.Builder(
            name = "DoDisturbOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-1.41f, 0f, -2.73f, 0.37f, -3.88f, 1.01f)
                lineToRelative(6f, 5.99f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-0.88f)
                lineTo(19f, 15.88f)
                curveToRelative(0.63f, -1.15f, 1f, -2.47f, 1f, -3.88f)
                curveToRelative(0f, -4.41f, -3.59f, -8f, -8f, -8f)
                close()
                moveToRelative(0f, 16f)
                curveToRelative(1.56f, 0f, 3f, -0.45f, 4.23f, -1.23f)
                lineTo(10.46f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.46f)
                lineTo(5.23f, 7.77f)
                arcTo(7.846f, 7.846f, 0f, false, false, 4f, 12f)
                curveToRelative(0f, 4.41f, 3.59f, 8f, 8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                curveToRelative(0f, 1.41f, -0.37f, 2.73f, -1.01f, 3.88f)
                lineToRelative(1.46f, 1.46f)
                arcTo(9.96f, 9.96f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                arcToRelative(9.9f, 9.9f, 0f, false, false, -5.33f, 1.55f)
                lineToRelative(1.46f, 1.46f)
                arcTo(7.883f, 7.883f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(5f, 7f)
                horizontalLineToRelative(-2.88f)
                lineToRelative(2f, 2f)
                horizontalLineTo(17f)
                close()
                moveTo(2.41f, 2.13f)
                lineTo(1f, 3.54f)
                lineToRelative(2.78f, 2.78f)
                arcTo(9.92f, 9.92f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.11f, 0f, 4.07f, -0.66f, 5.68f, -1.78f)
                lineTo(20.46f, 23f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.41f, 2.13f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -1.56f, 0.45f, -3f, 1.23f, -4.23f)
                lineTo(8.46f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.46f)
                lineToRelative(5.77f, 5.77f)
                arcTo(7.846f, 7.846f, 0f, false, true, 12f, 20f)
                close()
            }
        }.build()
        return _DoDisturbOff!!
    }

@Suppress("ObjectPropertyName")
private var _DoDisturbOff: ImageVector? = null
