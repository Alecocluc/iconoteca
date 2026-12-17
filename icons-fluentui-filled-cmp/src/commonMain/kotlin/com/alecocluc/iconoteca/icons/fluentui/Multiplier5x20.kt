package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier5x20: ImageVector
    get() {
        if (_Multiplier5x20 != null) {
            return _Multiplier5x20!!
        }
        _Multiplier5x20 = ImageVector.Builder(
            name = "Multiplier5x20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 6.68f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 6f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.68f)
                lineToRelative(-0.1f, 1.13f)
                lineToRelative(0.44f, -0.06f)
                arcToRelative(2.85f, 2.85f, 0f, true, true, 0.36f, 5.68f)
                curveToRelative(-0.75f, 0f, -1.5f, -0.3f, -2.03f, -0.84f)
                lineToRelative(-0.38f, -0.38f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.38f, 0.38f)
                arcToRelative(1.36f, 1.36f, 0f, false, false, 2.34f, -0.95f)
                curveToRelative(0f, -0.82f, -0.72f, -1.45f, -1.53f, -1.34f)
                lineToRelative(-1.37f, 0.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.85f, -0.8f)
                lineToRelative(0.25f, -2.76f)
                close()
                moveTo(5f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(8.28f, -3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.72f, 0.72f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(0.72f, -0.72f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.72f, -0.72f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-0.72f, 0.72f)
                lineToRelative(-0.72f, -0.72f)
                close()
            }
        }.build()
        return _Multiplier5x20!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x20: ImageVector? = null
