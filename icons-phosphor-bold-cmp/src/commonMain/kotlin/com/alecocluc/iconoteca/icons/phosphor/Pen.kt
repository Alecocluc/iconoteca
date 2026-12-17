package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pen: ImageVector
    get() {
        if (_Pen != null) {
            return _Pen!!
        }
        _Pen = ImageVector.Builder(
            name = "Pen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.15f, 70.54f)
                lineTo(185.46f, 25.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(33.86f, 149.17f)
                arcTo(19.86f, 19.86f, 0f, false, false, 28f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(92.69f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, 14.14f, -5.86f)
                lineToRelative(79.46f, -79.45f)
                lineToRelative(4.16f, 13.89f)
                lineToRelative(-34.93f, 34.93f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(40f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, 3f, -11.94f)
                lineToRelative(-9.94f, -33.13f)
                lineToRelative(24.59f, -24.59f)
                arcTo(20f, 20f, 0f, false, false, 230.15f, 70.54f)
                close()
                moveTo(65f, 152f)
                lineToRelative(71f, -71f)
                lineToRelative(39f, 39f)
                lineToRelative(-71f, 71f)
                close()
                moveTo(52f, 173f)
                lineToRelative(31f, 31f)
                horizontalLineTo(52f)
                close()
                moveTo(192f, 103f)
                lineTo(153f, 64f)
                lineToRelative(18.34f, -18.34f)
                lineToRelative(39f, 39f)
                close()
            }
        }.build()
        return _Pen!!
    }

@Suppress("ObjectPropertyName")
private var _Pen: ImageVector? = null
