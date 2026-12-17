package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Flashlight: ImageVector
    get() {
        if (_Flashlight != null) {
            return _Flashlight!!
        }
        _Flashlight = ImageVector.Builder(
            name = "Flashlight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 12f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 32f)
                verticalLineTo(77.33f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 4f, 12f)
                lineTo(76f, 116f)
                verticalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(116f)
                lineToRelative(20f, -26.67f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, 4f, -12f)
                verticalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 184f, 12f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineTo(52f)
                horizontalLineTo(76f)
                verticalLineTo(36f)
                close()
                moveToRelative(-20f, 66.67f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -4f, 12f)
                verticalLineTo(220f)
                horizontalLineTo(100f)
                verticalLineTo(114.67f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -4f, -12f)
                lineTo(76f, 76f)
                horizontalLineTo(180f)
                close()
                moveTo(140f, 120f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _Flashlight!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight: ImageVector? = null
