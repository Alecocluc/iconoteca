package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Radar20: ImageVector
    get() {
        if (_Radar20 != null) {
            return _Radar20!!
        }
        _Radar20 = ImageVector.Builder(
            name = "Radar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.28f, 3.24f)
                lineToRelative(-1.09f, 1.1f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 1.4f, 10.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.07f, 1.06f)
                arcToRelative(8f, 8f, 0f, true, true, -1.38f, -12.42f)
                close()
                moveToRelative(-3.3f, 3.3f)
                lineToRelative(1.17f, -1.17f)
                arcToRelative(5.1f, 5.1f, 0f, true, false, 1.46f, 8.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                arcToRelative(3.6f, 3.6f, 0f, true, true, -1.56f, -6.01f)
                close()
                moveToRelative(4.8f, -2.32f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4.33f, 4.33f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(4.33f, -4.33f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(1.47f, 9.03f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(16.5f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(1.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-0.75f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(15f, 11.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-0.75f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _Radar20!!
    }

@Suppress("ObjectPropertyName")
private var _Radar20: ImageVector? = null
