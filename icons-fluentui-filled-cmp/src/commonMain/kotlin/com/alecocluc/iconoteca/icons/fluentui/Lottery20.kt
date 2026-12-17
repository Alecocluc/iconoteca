package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Lottery20: ImageVector
    get() {
        if (_Lottery20 != null) {
            return _Lottery20!!
        }
        _Lottery20 = ImageVector.Builder(
            name = "Lottery20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.44f, 3.25f)
                curveToRelative(-0.98f, 0.32f, -1.83f, 0.94f, -2.44f, 1.75f)
                arcToRelative(5.01f, 5.01f, 0f, false, false, -2.44f, -1.75f)
                arcToRelative(3f, 3f, 0f, false, true, 4.88f, 0f)
                close()
                moveToRelative(-8.81f, 7.97f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 5.85f, -5.2f)
                arcToRelative(4f, 4f, 0f, true, false, -5.85f, 5.2f)
                close()
                moveToRelative(12.74f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -5.85f, -5.2f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 5.85f, 5.2f)
                close()
                moveToRelative(-0.87f, 1.28f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.5f, -2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.24f)
                lineToRelative(-0.32f, 0.48f)
                arcToRelative(7.65f, 7.65f, 0f, false, false, -1.17f, 2.96f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.12f)
                curveToRelative(0.1f, -0.9f, 0.56f, -1.82f, 1.02f, -2.54f)
                arcToRelative(11.1f, 11.1f, 0f, false, true, 0.84f, -1.17f)
                lineToRelative(0.01f, -0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.37f, -0.83f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _Lottery20!!
    }

@Suppress("ObjectPropertyName")
private var _Lottery20: ImageVector? = null
