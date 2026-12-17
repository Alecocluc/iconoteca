package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PersonOff: ImageVector
    get() {
        if (_PersonOff != null) {
            return _PersonOff!!
        }
        _PersonOff = ImageVector.Builder(
            name = "PersonOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(15.17f, 18f)
                lineToRelative(-3f, -3f)
                horizontalLineTo(12f)
                curveToRelative(-2.37f, 0f, -4.29f, 0.73f, -5.48f, 1.34f)
                curveToRelative(-0.32f, 0.16f, -0.52f, 0.5f, -0.52f, 0.88f)
                verticalLineTo(18f)
                horizontalLineToRelative(9.17f)
                close()
                moveTo(10.13f, 7.3f)
                arcTo(1.99f, 1.99f, 0f, false, true, 12f, 6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                curveToRelative(0f, 0.86f, -0.54f, 1.59f, -1.3f, 1.87f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20f, 17.17f)
                lineToRelative(-3.37f, -3.38f)
                curveToRelative(0.64f, 0.22f, 1.23f, 0.48f, 1.77f, 0.76f)
                curveToRelative(0.97f, 0.51f, 1.58f, 1.52f, 1.6f, 2.62f)
                close()
                moveToRelative(1.19f, 4.02f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-2.61f, -2.6f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, 0.61f, -2.15f, 1.61f, -2.66f)
                curveToRelative(1.29f, -0.66f, 2.87f, -1.22f, 4.67f, -1.45f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.39f, 18.38f)
                close()
                moveTo(15.17f, 18f)
                lineToRelative(-3f, -3f)
                horizontalLineTo(12f)
                curveToRelative(-2.37f, 0f, -4.29f, 0.73f, -5.48f, 1.34f)
                curveToRelative(-0.32f, 0.16f, -0.52f, 0.5f, -0.52f, 0.88f)
                verticalLineTo(18f)
                horizontalLineToRelative(9.17f)
                close()
                moveTo(12f, 6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                curveToRelative(0f, 0.86f, -0.54f, 1.59f, -1.3f, 1.87f)
                lineToRelative(1.48f, 1.48f)
                arcToRelative(3.999f, 3.999f, 0f, true, false, -5.53f, -5.53f)
                lineToRelative(1.48f, 1.48f)
                arcTo(1.99f, 1.99f, 0f, false, true, 12f, 6f)
                close()
            }
        }.build()
        return _PersonOff!!
    }

@Suppress("ObjectPropertyName")
private var _PersonOff: ImageVector? = null
