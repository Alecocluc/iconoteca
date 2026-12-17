package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Flask: ImageVector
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
                moveTo(221.69f, 199.77f)
                lineTo(160f, 96.92f)
                verticalLineTo(40f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineTo(96.92f)
                lineTo(34.31f, 199.77f)
                arcTo(16f, 16f, 0f, false, false, 48f, 224f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 13.72f, -24.23f)
                close()
                moveToRelative(-90.08f, -42.91f)
                curveToRelative(-15.91f, -8.05f, -31.05f, -12.32f, -45.22f, -12.81f)
                lineToRelative(24.47f, -40.8f)
                arcTo(7.93f, 7.93f, 0f, false, false, 112f, 99.14f)
                verticalLineTo(40f)
                horizontalLineToRelative(32f)
                verticalLineTo(99.14f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 1.14f, 4.11f)
                lineTo(183.36f, 167f)
                curveTo(171.4f, 169.34f, 154.29f, 168.34f, 131.61f, 156.86f)
                close()
            }
        }.build()
        return _Flask!!
    }

@Suppress("ObjectPropertyName")
private var _Flask: ImageVector? = null
