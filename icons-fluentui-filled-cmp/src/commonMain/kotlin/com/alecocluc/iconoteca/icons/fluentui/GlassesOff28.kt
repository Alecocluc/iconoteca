package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlassesOff28: ImageVector
    get() {
        if (_GlassesOff28 != null) {
            return _GlassesOff28!!
        }
        _GlassesOff28 = ImageVector.Builder(
            name = "GlassesOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.33f, 4.34f)
                lineToRelative(-3.58f, 3.54f)
                lineToRelative(-0.3f, 0.28f)
                lineToRelative(-0.02f, 0.03f)
                curveToRelative(-0.4f, 0.48f, -0.65f, 1.1f, -0.65f, 1.78f)
                verticalLineToRelative(4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineToRelative(3.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 13f, 17.25f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(0.19f)
                lineTo(15f, 16.06f)
                verticalLineToRelative(1.19f)
                arcTo(3.75f, 3.75f, 0f, false, false, 18.75f, 21f)
                horizontalLineToRelative(1.19f)
                lineToRelative(4.78f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(6.16f, 8.28f)
                horizontalLineTo(5.77f)
                lineToRelative(1.85f, -1.82f)
                lineToRelative(1.82f, 1.82f)
                close()
                moveTo(9.19f, 6f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.19f)
                close()
                moveToRelative(14.64f, 14.65f)
                lineToRelative(-8.57f, -8.57f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.49f, -1.58f)
                horizontalLineToRelative(4.48f)
                lineToRelative(-2.67f, -2.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.88f, -0.36f)
                horizontalLineToRelative(-1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.43f)
                curveToRelative(0.72f, 0f, 1.42f, 0.28f, 1.93f, 0.8f)
                lineToRelative(4.42f, 4.35f)
                lineToRelative(0.3f, 0.3f)
                lineToRelative(0.02f, 0.02f)
                curveToRelative(0.4f, 0.48f, 0.65f, 1.1f, 0.65f, 1.78f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.5f, -0.89f, 2.8f, -2.17f, 3.4f)
                close()
            }
        }.build()
        return _GlassesOff28!!
    }

@Suppress("ObjectPropertyName")
private var _GlassesOff28: ImageVector? = null
