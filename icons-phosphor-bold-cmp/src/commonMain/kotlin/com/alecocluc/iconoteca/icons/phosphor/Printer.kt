package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Printer: ImageVector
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
                moveTo(214.67f, 68f)
                horizontalLineTo(204f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 40f)
                verticalLineTo(68f)
                horizontalLineTo(41.33f)
                curveTo(25.16f, 68f, 12f, 80.56f, 12f, 96f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(52f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(188f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                curveTo(244f, 80.56f, 230.84f, 68f, 214.67f, 68f)
                close()
                moveTo(76f, 52f)
                horizontalLineTo(180f)
                verticalLineTo(68f)
                horizontalLineTo(76f)
                close()
                moveTo(180f, 204f)
                horizontalLineTo(76f)
                verticalLineTo(172f)
                horizontalLineTo(180f)
                close()
                moveToRelative(40f, -40f)
                horizontalLineTo(204f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4f)
                horizontalLineTo(36f)
                verticalLineTo(96f)
                curveToRelative(0f, -2.17f, 2.44f, -4f, 5.33f, -4f)
                horizontalLineTo(214.67f)
                curveToRelative(2.89f, 0f, 5.33f, 1.83f, 5.33f, 4f)
                close()
                moveToRelative(-16f, -44f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 204f, 120f)
                close()
            }
        }.build()
        return _Printer!!
    }

@Suppress("ObjectPropertyName")
private var _Printer: ImageVector? = null
