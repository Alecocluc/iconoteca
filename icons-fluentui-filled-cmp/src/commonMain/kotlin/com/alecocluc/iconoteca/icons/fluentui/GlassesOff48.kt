package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlassesOff48: ImageVector
    get() {
        if (_GlassesOff48 != null) {
            return _GlassesOff48!!
        }
        _GlassesOff48 = ImageVector.Builder(
            name = "GlassesOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(34.23f, 36f)
                lineToRelative(7.64f, 7.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(6.83f, 6.84f)
                lineToRelative(-5.74f, 6.21f)
                arcTo(4.52f, 4.52f, 0f, false, false, 4f, 22.42f)
                verticalLineToRelative(7.08f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(0.73f)
                lineTo(26f, 27.77f)
                verticalLineToRelative(1.73f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(1.73f)
                close()
                moveToRelative(-18f, -18f)
                horizontalLineTo(9.96f)
                lineToRelative(3.01f, -3.26f)
                lineTo(16.23f, 18f)
                close()
                moveTo(44f, 29.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -3.93f, 5.97f)
                lineTo(26.1f, 21.51f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30.5f, 18f)
                horizontalLineToRelative(7.54f)
                lineToRelative(-4.57f, -4.94f)
                curveToRelative(-0.33f, -0.36f, -0.8f, -0.56f, -1.28f, -0.56f)
                horizontalLineToRelative(-2.94f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(2.94f)
                curveToRelative(1.18f, 0f, 2.31f, 0.5f, 3.12f, 1.36f)
                lineToRelative(7.23f, 7.82f)
                arcTo(4.52f, 4.52f, 0f, false, true, 44f, 22.42f)
                verticalLineToRelative(7.08f)
                close()
                moveToRelative(-25.25f, -17f)
                horizontalLineTo(17.1f)
                lineToRelative(-2.37f, -2.36f)
                curveToRelative(0.35f, -0.1f, 0.71f, -0.14f, 1.08f, -0.14f)
                horizontalLineToRelative(2.94f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                close()
            }
        }.build()
        return _GlassesOff48!!
    }

@Suppress("ObjectPropertyName")
private var _GlassesOff48: ImageVector? = null
