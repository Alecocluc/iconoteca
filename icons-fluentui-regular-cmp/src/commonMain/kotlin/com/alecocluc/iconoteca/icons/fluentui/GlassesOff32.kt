package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlassesOff32: ImageVector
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
                moveTo(28.3f, 29.7f)
                lineTo(22.58f, 24f)
                horizontalLineTo(21.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-1.09f)
                lineTo(15.59f, 17f)
                horizontalLineTo(15f)
                verticalLineToRelative(2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-4f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 19.5f)
                verticalLineToRelative(-4.58f)
                curveToRelative(0f, -0.83f, 0.3f, -1.64f, 0.84f, -2.27f)
                lineToRelative(3.88f, -4.52f)
                lineToRelative(-4.43f, -4.42f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                close()
                moveTo(8.12f, 9.56f)
                lineTo(6.03f, 12f)
                horizontalLineToRelative(4.56f)
                lineTo(8.13f, 9.55f)
                close()
                moveToRelative(9.27f, 4.32f)
                lineToRelative(1.6f, 1.6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 20.5f, 14f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.47f, 2.5f)
                lineToRelative(1.67f, 1.67f)
                arcTo(4.5f, 4.5f, 0f, false, false, 30f, 19.5f)
                verticalLineToRelative(-4.58f)
                curveToRelative(0f, -0.83f, -0.3f, -1.64f, -0.84f, -2.27f)
                lineTo(24.5f, 7.22f)
                arcTo(3.5f, 3.5f, 0f, false, false, 21.85f, 6f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.85f)
                curveToRelative(0.44f, 0f, 0.85f, 0.2f, 1.14f, 0.52f)
                lineTo(25.97f, 12f)
                horizontalLineTo(20.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.1f, 1.87f)
                close()
                moveTo(11.53f, 8f)
                lineTo(9.58f, 6.05f)
                curveToRelative(0.19f, -0.03f, 0.38f, -0.05f, 0.57f, -0.05f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.47f)
                close()
                moveTo(13f, 19.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
        }.build()
        return _GlassesOff32!!
    }

@Suppress("ObjectPropertyName")
private var _GlassesOff32: ImageVector? = null
