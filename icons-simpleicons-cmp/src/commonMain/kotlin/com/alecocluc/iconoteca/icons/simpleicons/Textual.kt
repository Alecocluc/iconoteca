package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Textual: ImageVector
    get() {
        if (_Textual != null) {
            return _Textual!!
        }
        _Textual = ImageVector.Builder(
            name = "Textual",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.746f, 2.731f)
                horizontalLineTo(24f)
                lineToRelative(-1.722f, 3.873f)
                lineToRelative(-3.143f, 1.768f)
                horizontalLineTo(17f)
                lineToRelative(-5.182f, 10.552f)
                lineToRelative(-3.128f, 2.345f)
                horizontalLineTo(5.283f)
                lineToRelative(0.747f, -11.216f)
                horizontalLineTo(1.67f)
                lineTo(0f, 6.296f)
                lineToRelative(2.511f, -1.884f)
                horizontalLineToRelative(8.246f)
                close()
                moveTo(2.709f, 5.006f)
                lineToRelative(-1.45f, 1.088f)
                horizontalLineToRelative(8.952f)
                lineToRelative(0.249f, -1.088f)
                close()
                moveTo(0.825f, 6.69f)
                lineToRelative(1.23f, 2.77f)
                horizontalLineToRelative(4.611f)
                lineToRelative(-0.747f, 11.215f)
                horizontalLineToRelative(0.941f)
                lineTo(10.074f, 6.69f)
                close()
                moveToRelative(7.567f, 13.985f)
                lineToRelative(5.232f, -12.897f)
                horizontalLineToRelative(5.24f)
                lineToRelative(1.23f, -2.77f)
                horizontalLineTo(11.07f)
                lineTo(7.469f, 20.675f)
                close()
                moveToRelative(14.02f, -17.35f)
                horizontalLineToRelative(-8.508f)
                lineToRelative(-1.935f, 1.087f)
                horizontalLineToRelative(8.505f)
                close()
            }
        }.build()
        return _Textual!!
    }

@Suppress("ObjectPropertyName")
private var _Textual: ImageVector? = null
