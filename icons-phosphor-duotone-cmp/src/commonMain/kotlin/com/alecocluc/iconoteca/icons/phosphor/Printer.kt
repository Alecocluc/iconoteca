package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Printer: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 96f)
                verticalLineToRelative(80f)
                horizontalLineTo(192f)
                verticalLineTo(152f)
                horizontalLineTo(64f)
                verticalLineToRelative(24f)
                horizontalLineTo(24f)
                verticalLineTo(96f)
                curveToRelative(0f, -8.84f, 7.76f, -16f, 17.33f, -16f)
                horizontalLineTo(214.67f)
                curveTo(224.24f, 80f, 232f, 87.16f, 232f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.67f, 72f)
                horizontalLineTo(200f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(72f)
                horizontalLineTo(41.33f)
                curveTo(27.36f, 72f, 16f, 82.77f, 16f, 96f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(56f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                curveTo(240f, 82.77f, 228.64f, 72f, 214.67f, 72f)
                close()
                moveTo(72f, 48f)
                horizontalLineTo(184f)
                verticalLineTo(72f)
                horizontalLineTo(72f)
                close()
                moveTo(184f, 208f)
                horizontalLineTo(72f)
                verticalLineTo(160f)
                horizontalLineTo(184f)
                close()
                moveToRelative(40f, -40f)
                horizontalLineTo(200f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                horizontalLineTo(32f)
                verticalLineTo(96f)
                curveToRelative(0f, -4.41f, 4.19f, -8f, 9.33f, -8f)
                horizontalLineTo(214.67f)
                curveToRelative(5.14f, 0f, 9.33f, 3.59f, 9.33f, 8f)
                close()
                moveToRelative(-24f, -52f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 116f)
                close()
            }
        }.build()
        return _Printer!!
    }

@Suppress("ObjectPropertyName")
private var _Printer: ImageVector? = null
