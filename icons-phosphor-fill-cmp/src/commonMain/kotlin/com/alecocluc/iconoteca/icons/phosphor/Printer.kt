package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Printer: ImageVector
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
                moveTo(240f, 96f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(200f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(184f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                curveToRelative(0f, -13.23f, 11.36f, -24f, 25.33f, -24f)
                horizontalLineTo(56f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(72f)
                horizontalLineToRelative(14.67f)
                curveTo(228.64f, 72f, 240f, 82.77f, 240f, 96f)
                close()
                moveTo(72f, 72f)
                horizontalLineTo(184f)
                verticalLineTo(48f)
                horizontalLineTo(72f)
                close()
                moveToRelative(112f, 88f)
                horizontalLineTo(72f)
                verticalLineToRelative(48f)
                horizontalLineTo(184f)
                close()
                moveToRelative(16f, -44f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 200f, 116f)
                close()
            }
        }.build()
        return _Printer!!
    }

@Suppress("ObjectPropertyName")
private var _Printer: ImageVector? = null
