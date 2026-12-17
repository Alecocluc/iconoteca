package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Printer: ImageVector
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
                moveTo(214.67f, 76f)
                horizontalLineTo(196f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(76f)
                horizontalLineTo(41.33f)
                curveTo(29.57f, 76f, 20f, 85f, 20f, 96f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(60f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(180f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(96f)
                curveTo(236f, 85f, 226.43f, 76f, 214.67f, 76f)
                close()
                moveTo(68f, 44f)
                horizontalLineTo(188f)
                verticalLineTo(76f)
                horizontalLineTo(68f)
                close()
                moveTo(188f, 212f)
                horizontalLineTo(68f)
                verticalLineTo(156f)
                horizontalLineTo(188f)
                close()
                moveToRelative(40f, -40f)
                horizontalLineTo(196f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(28f)
                verticalLineTo(96f)
                curveToRelative(0f, -6.62f, 6f, -12f, 13.33f, -12f)
                horizontalLineTo(214.67f)
                curveTo(222f, 84f, 228f, 89.38f, 228f, 96f)
                close()
                moveToRelative(-32f, -56f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 196f, 116f)
                close()
            }
        }.build()
        return _Printer!!
    }

@Suppress("ObjectPropertyName")
private var _Printer: ImageVector? = null
