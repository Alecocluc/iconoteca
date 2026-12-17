package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Airplane: ImageVector
    get() {
        if (_Airplane != null) {
            return _Airplane!!
        }
        _Airplane = ImageVector.Builder(
            name = "Airplane",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.37f, 125.27f)
                lineTo(164f, 88.58f)
                verticalLineTo(48f)
                arcToRelative(36f, 36f, 0f, false, false, -72f, 0f)
                verticalLineTo(88.58f)
                lineTo(18.63f, 125.27f)
                arcTo(12f, 12f, 0f, false, false, 12f, 136f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 14.35f, 11.77f)
                lineTo(92f, 166.64f)
                verticalLineTo(179f)
                lineTo(79.51f, 191.51f)
                arcTo(12f, 12f, 0f, false, false, 76f, 200f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 16.46f, 11.14f)
                lineTo(128f, 228.92f)
                lineToRelative(35.54f, 14.22f)
                arcTo(11.91f, 11.91f, 0f, false, false, 168f, 244f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.49f)
                lineTo(164f, 179f)
                verticalLineTo(166.64f)
                lineToRelative(65.65f, 13.13f)
                arcTo(12f, 12f, 0f, false, false, 244f, 168f)
                verticalLineTo(136f)
                arcTo(12f, 12f, 0f, false, false, 237.37f, 125.27f)
                close()
                moveTo(220f, 153.36f)
                lineToRelative(-65.65f, -13.13f)
                arcTo(12f, 12f, 0f, false, false, 140f, 152f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 3.51f, 8.49f)
                lineTo(156f, 205f)
                verticalLineToRelative(9.31f)
                lineToRelative(-23.54f, -9.42f)
                arcToRelative(12f, 12f, 0f, false, false, -8.92f, 0f)
                lineTo(100f, 214.28f)
                verticalLineTo(205f)
                lineToRelative(12.49f, -12.48f)
                arcTo(12f, 12f, 0f, false, false, 116f, 184f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -14.35f, -11.77f)
                lineTo(36f, 153.36f)
                verticalLineToRelative(-9.94f)
                lineToRelative(73.37f, -36.69f)
                arcTo(12f, 12f, 0f, false, false, 116f, 96f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 6.63f, 10.73f)
                lineTo(220f, 143.42f)
                close()
            }
        }.build()
        return _Airplane!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane: ImageVector? = null
