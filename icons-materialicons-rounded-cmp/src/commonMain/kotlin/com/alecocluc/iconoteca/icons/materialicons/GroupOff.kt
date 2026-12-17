package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.GroupOff: ImageVector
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
                moveTo(7.24f, 4.41f)
                arcToRelative(3.996f, 3.996f, 0f, false, true, 5.35f, 5.35f)
                lineTo(7.24f, 4.41f)
                close()
                moveToRelative(13.95f, 16.78f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineToRelative(-2.99f, -2.99f)
                arcTo(1f, 1f, 0f, false, true, 16f, 20f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -2.66f, 5.33f, -4f, 8f, -4f)
                curveToRelative(0.37f, 0f, 0.8f, 0.03f, 1.25f, 0.08f)
                lineTo(9.17f, 12f)
                horizontalLineTo(9f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                verticalLineToRelative(-0.17f)
                lineTo(1.39f, 4.22f)
                arcTo(0.996f, 0.996f, 0f, true, true, 2.8f, 2.81f)
                lineToRelative(18.39f, 18.38f)
                close()
                moveToRelative(-2.3f, -5.12f)
                curveToRelative(-0.29f, -1.22f, -1.13f, -2.19f, -2.23f, -2.94f)
                curveToRelative(2.76f, 0.4f, 6.34f, 1.69f, 6.34f, 3.87f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.32f, -0.15f, 0.6f, -0.38f, 0.79f)
                lineToRelative(-3.73f, -3.72f)
                close()
            }
        }.build()
        return _GroupOff!!
    }

@Suppress("ObjectPropertyName")
private var _GroupOff: ImageVector? = null
