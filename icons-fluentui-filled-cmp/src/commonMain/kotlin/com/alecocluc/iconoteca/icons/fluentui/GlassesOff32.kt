package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlassesOff32: ImageVector
    get() {
        if (_GlassesOff32 != null) {
            return _GlassesOff32!!
        }
        _GlassesOff32 = ImageVector.Builder(
            name = "GlassesOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.59f, 24f)
                lineToRelative(5.7f, 5.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(4.43f, 4.43f)
                lineToRelative(-3.88f, 4.52f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 14.92f)
                verticalLineToRelative(4.58f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineToRelative(4f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(0.59f)
                lineTo(17f, 18.41f)
                verticalLineToRelative(1.09f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineToRelative(1.09f)
                close()
                moveToRelative(-12f, -12f)
                horizontalLineTo(6.03f)
                lineToRelative(2.1f, -2.45f)
                lineTo(10.6f, 12f)
                close()
                moveTo(27.2f, 23.67f)
                lineToRelative(-9.8f, -9.8f)
                arcTo(3.5f, 3.5f, 0f, false, true, 20.5f, 12f)
                horizontalLineToRelative(5.47f)
                lineToRelative(-2.98f, -3.48f)
                arcTo(1.5f, 1.5f, 0f, false, false, 21.85f, 8f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.85f)
                curveToRelative(1.02f, 0f, 2f, 0.45f, 2.66f, 1.22f)
                lineToRelative(4.65f, 5.43f)
                curveToRelative(0.54f, 0.63f, 0.84f, 1.44f, 0.84f, 2.27f)
                verticalLineToRelative(4.58f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -2.8f, 4.17f)
                close()
                moveTo(9.58f, 6.05f)
                lineTo(11.53f, 8f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1.85f)
                curveToRelative(-0.2f, 0f, -0.38f, 0.02f, -0.57f, 0.05f)
                close()
            }
        }.build()
        return _GlassesOff32!!
    }

@Suppress("ObjectPropertyName")
private var _GlassesOff32: ImageVector? = null
