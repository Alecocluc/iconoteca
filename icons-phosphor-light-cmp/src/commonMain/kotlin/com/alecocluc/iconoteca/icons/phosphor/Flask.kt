package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Flask: ImageVector
    get() {
        if (_Flask != null) {
            return _Flask!!
        }
        _Flask = ImageVector.Builder(
            name = "Flask",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 200.8f)
                lineTo(158f, 97.48f)
                verticalLineTo(38f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(98f)
                verticalLineTo(97.48f)
                lineTo(36f, 200.8f)
                arcTo(14f, 14f, 0f, false, false, 48f, 222f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 12f, -21.2f)
                close()
                moveTo(109.15f, 102.23f)
                arcToRelative(6f, 6f, 0f, false, false, 0.85f, -3.09f)
                verticalLineTo(38f)
                horizontalLineToRelative(36f)
                verticalLineTo(99.14f)
                arcToRelative(6f, 6f, 0f, false, false, 0.85f, 3.09f)
                lineToRelative(39.65f, 66.08f)
                curveToRelative(-12.41f, 3.16f, -30.86f, 3f, -55.79f, -9.66f)
                curveToRelative(-16.94f, -8.58f, -33f, -12.8f, -47.83f, -12.64f)
                close()
                moveTo(209.72f, 209f)
                arcToRelative(2f, 2f, 0f, false, true, -1.74f, 1f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -1.71f, -3f)
                lineToRelative(29f, -48.41f)
                curveToRelative(14.89f, -2.08f, 31.68f, 1.55f, 49.94f, 10.79f)
                curveTo(144f, 178.8f, 159.67f, 182f, 172.42f, 182f)
                arcTo(67.89f, 67.89f, 0f, false, false, 192.89f, 179f)
                lineToRelative(16.8f, 28f)
                arcTo(2f, 2f, 0f, false, true, 209.72f, 209f)
                close()
            }
        }.build()
        return _Flask!!
    }

@Suppress("ObjectPropertyName")
private var _Flask: ImageVector? = null
