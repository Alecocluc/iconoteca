package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Printer: ImageVector
    get() {
        if (_Printer != null) {
            return _Printer!!
        }
        _Printer = ImageVector.Builder(
            name = "Printer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.67f, 74f)
                horizontalLineTo(198f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(74f)
                horizontalLineTo(41.33f)
                curveTo(28.47f, 74f, 18f, 83.87f, 18f, 96f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(58f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(182f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(96f)
                curveTo(238f, 83.87f, 227.53f, 74f, 214.67f, 74f)
                close()
                moveTo(70f, 46f)
                horizontalLineTo(186f)
                verticalLineTo(74f)
                horizontalLineTo(70f)
                close()
                moveTo(186f, 210f)
                horizontalLineTo(70f)
                verticalLineTo(158f)
                horizontalLineTo(186f)
                close()
                moveToRelative(40f, -40f)
                horizontalLineTo(198f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(18f)
                horizontalLineTo(30f)
                verticalLineTo(96f)
                curveToRelative(0f, -5.51f, 5.08f, -10f, 11.33f, -10f)
                horizontalLineTo(214.67f)
                curveTo(220.92f, 86f, 226f, 90.49f, 226f, 96f)
                close()
                moveToRelative(-28f, -54f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 198f, 116f)
                close()
            }
        }.build()
        return _Printer!!
    }

@Suppress("ObjectPropertyName")
private var _Printer: ImageVector? = null
