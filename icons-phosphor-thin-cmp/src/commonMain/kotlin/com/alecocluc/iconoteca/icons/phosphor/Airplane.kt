package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Airplane: ImageVector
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
                moveTo(233.79f, 132.42f)
                lineTo(156f, 93.53f)
                verticalLineTo(48f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineTo(93.53f)
                lineTo(22.21f, 132.42f)
                arcTo(4f, 4f, 0f, false, false, 20f, 136f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 4.78f, 3.92f)
                lineToRelative(75.22f, -15f)
                verticalLineToRelative(25.46f)
                lineTo(85.17f, 197.17f)
                arcTo(4f, 4f, 0f, false, false, 84f, 200f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.49f, 3.71f)
                lineTo(128f, 220.31f)
                lineToRelative(38.51f, 15.4f)
                arcTo(3.87f, 3.87f, 0f, false, false, 168f, 236f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 2.24f, -0.69f)
                arcTo(4f, 4f, 0f, false, false, 172f, 232f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, -1.17f, -2.83f)
                lineTo(156f, 182.34f)
                verticalLineTo(156.88f)
                lineToRelative(75.22f, 15f)
                arcTo(4f, 4f, 0f, false, false, 236f, 168f)
                verticalLineTo(136f)
                arcTo(4f, 4f, 0f, false, false, 233.79f, 132.42f)
                close()
                moveTo(228f, 163.12f)
                lineToRelative(-75.22f, -15f)
                arcTo(4f, 4f, 0f, false, false, 148f, 152f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 1.17f, 2.83f)
                lineTo(164f, 201.66f)
                verticalLineToRelative(24.43f)
                lineToRelative(-34.51f, -13.8f)
                arcToRelative(4f, 4f, 0f, false, false, -3f, 0f)
                lineTo(92f, 226.09f)
                verticalLineTo(201.66f)
                lineToRelative(14.83f, -14.83f)
                arcTo(4f, 4f, 0f, false, false, 108f, 184f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -4.78f, -3.92f)
                lineTo(28f, 163.12f)
                verticalLineTo(138.47f)
                lineToRelative(77.79f, -38.89f)
                arcTo(4f, 4f, 0f, false, false, 108f, 96f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 2.21f, 3.58f)
                lineTo(228f, 138.47f)
                close()
            }
        }.build()
        return _Airplane!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane: ImageVector? = null
