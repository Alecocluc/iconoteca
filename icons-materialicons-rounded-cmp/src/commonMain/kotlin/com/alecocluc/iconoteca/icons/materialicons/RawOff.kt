package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RawOff: ImageVector
    get() {
        if (_RawOff != null) {
            return _RawOff!!
        }
        _RawOff = ImageVector.Builder(
            name = "RawOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.55f, 9f)
                curveToRelative(-0.33f, 0f, -0.63f, 0.23f, -0.71f, 0.55f)
                lineToRelative(-0.6f, 2.45f)
                lineToRelative(-0.56f, -2.26f)
                curveToRelative(-0.1f, -0.44f, -0.49f, -0.74f, -0.94f, -0.74f)
                reflectiveCurveToRelative(-0.84f, 0.3f, -0.94f, 0.74f)
                lineTo(16.24f, 12f)
                lineToRelative(-0.6f, -2.45f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -1.42f, 0.35f)
                lineToRelative(0.5f, 1.99f)
                lineToRelative(2.42f, 2.42f)
                curveToRelative(0f, -0.01f, 0.01f, -0.02f, 0.01f, -0.03f)
                lineToRelative(0.58f, -2.32f)
                lineToRelative(0.58f, 2.32f)
                curveToRelative(0.12f, 0.42f, 0.5f, 0.72f, 0.93f, 0.72f)
                reflectiveCurveToRelative(0.81f, -0.3f, 0.92f, -0.72f)
                lineToRelative(1.09f, -4.38f)
                arcToRelative(0.72f, 0.72f, 0f, false, false, -0.7f, -0.9f)
                close()
                moveTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineTo(6.17f, 9f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4.31f)
                curveToRelative(0f, 0.38f, 0.31f, 0.69f, 0.69f, 0.69f)
                horizontalLineToRelative(0.11f)
                curveToRelative(0.38f, 0f, 0.69f, -0.31f, 0.69f, -0.69f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.72f, 1.59f)
                curveToRelative(0.12f, 0.25f, 0.37f, 0.41f, 0.64f, 0.41f)
                curveToRelative(0.5f, 0f, 0.83f, -0.51f, 0.64f, -0.97f)
                lineTo(7.1f, 12.9f)
                curveToRelative(0.5f, -0.3f, 0.9f, -0.8f, 0.9f, -1.4f)
                verticalLineToRelative(-0.67f)
                lineToRelative(1.43f, 1.43f)
                lineToRelative(-0.45f, 1.84f)
                curveToRelative(-0.12f, 0.46f, 0.23f, 0.9f, 0.7f, 0.9f)
                curveToRelative(0.33f, 0f, 0.62f, -0.23f, 0.7f, -0.55f)
                lineToRelative(0.24f, -0.95f)
                horizontalLineToRelative(0.04f)
                lineToRelative(8.4f, 8.4f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                close()
                moveTo(6.5f, 11.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _RawOff!!
    }

@Suppress("ObjectPropertyName")
private var _RawOff: ImageVector? = null
