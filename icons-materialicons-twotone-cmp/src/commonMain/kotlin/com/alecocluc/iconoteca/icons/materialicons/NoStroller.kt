package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NoStroller: ImageVector
    get() {
        if (_NoStroller != null) {
            return _NoStroller!!
        }
        _NoStroller = ImageVector.Builder(
            name = "NoStroller",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8.1f, 5.27f)
                arcTo(7.09f, 7.09f, 0f, false, true, 10f, 5f)
                curveToRelative(0.29f, 0f, 0.58f, 0.02f, 0.86f, 0.05f)
                lineTo(9.49f, 6.67f)
                lineTo(8.1f, 5.27f)
                close()
                moveToRelative(6.9f, 6.9f)
                verticalLineTo(8.66f)
                lineToRelative(-1.61f, 1.89f)
                lineTo(15f, 12.17f)
                close()
                moveTo(12.17f, 15f)
                lineToRelative(-1.39f, -1.39f)
                lineTo(9.6f, 15f)
                horizontalLineToRelative(2.57f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 20f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(7f, -11.34f)
                verticalLineToRelative(3.51f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(-7.9f)
                curveToRelative(0.58f, -0.68f, 0.97f, -1.27f, 1.65f, -1.27f)
                curveToRelative(0.77f, 0f, 1.35f, 0.66f, 1.35f, 1.48f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.52f)
                curveTo(22f, 4.56f, 20.52f, 3f, 18.65f, 3f)
                curveToRelative(-1.66f, 0f, -2.54f, 1.27f, -3.18f, 2.03f)
                lineToRelative(-3.5f, 4.11f)
                lineToRelative(1.42f, 1.42f)
                lineTo(15f, 8.66f)
                close()
                moveToRelative(4.78f, 13.95f)
                lineToRelative(-1.91f, -1.91f)
                curveToRelative(-0.29f, 0.76f, -1.01f, 1.3f, -1.87f, 1.3f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                curveToRelative(0f, -0.86f, 0.54f, -1.58f, 1.3f, -1.87f)
                lineTo(14.17f, 17f)
                horizontalLineTo(7.43f)
                curveToRelative(-0.85f, 0f, -1.31f, -1f, -0.76f, -1.65f)
                lineToRelative(2.69f, -3.16f)
                lineToRelative(-7.97f, -7.97f)
                lineTo(2.8f, 2.81f)
                lineToRelative(7.86f, 7.86f)
                lineToRelative(1.42f, 1.42f)
                lineToRelative(9.11f, 9.11f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(12.17f, 15f)
                lineToRelative(-1.39f, -1.39f)
                lineTo(9.6f, 15f)
                horizontalLineToRelative(2.57f)
                close()
                moveTo(10f, 5f)
                curveToRelative(0.29f, 0f, 0.58f, 0.02f, 0.86f, 0.05f)
                lineTo(9.49f, 6.67f)
                lineToRelative(1.42f, 1.42f)
                lineTo(14.3f, 4.1f)
                curveTo(13.03f, 3.4f, 11.56f, 3f, 10f, 3f)
                curveToRelative(-1.23f, 0f, -2.4f, 0.25f, -3.47f, 0.7f)
                lineTo(8.1f, 5.27f)
                arcTo(7.09f, 7.09f, 0f, false, true, 10f, 5f)
                close()
            }
        }.build()
        return _NoStroller!!
    }

@Suppress("ObjectPropertyName")
private var _NoStroller: ImageVector? = null
