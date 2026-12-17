package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pulse20: ImageVector
    get() {
        if (_Pulse20 != null) {
            return _Pulse20!!
        }
        _Pulse20 = ImageVector.Builder(
            name = "Pulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.01f, 3f)
                curveToRelative(0.33f, 0f, 0.62f, 0.23f, 0.71f, 0.55f)
                lineToRelative(2.82f, 10.07f)
                lineToRelative(2.24f, -7.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.4f, -0.07f)
                lineTo(15.5f, 9.5f)
                horizontalLineToRelative(1.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.69f, -0.45f)
                lineToRelative(-0.7f, -1.65f)
                lineToRelative(-2.4f, 7.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.43f, -0.03f)
                lineTo(6.97f, 6.41f)
                lineToRelative(-1.25f, 4.06f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 11f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.7f)
                lineToRelative(1.83f, -5.97f)
                curveToRelative(0.1f, -0.32f, 0.4f, -0.53f, 0.73f, -0.53f)
                close()
            }
        }.build()
        return _Pulse20!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse20: ImageVector? = null
