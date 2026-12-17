package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallEnd48: ImageVector
    get() {
        if (_CallEnd48 != null) {
            return _CallEnd48!!
        }
        _CallEnd48 = ImageVector.Builder(
            name = "CallEnd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 14f)
                curveToRelative(-5.3f, 0f, -10.24f, 0.96f, -13.87f, 2.62f)
                curveToRelative(-3.52f, 1.61f, -6.29f, 4.14f, -6.12f, 7.47f)
                verticalLineToRelative(0.08f)
                lineToRelative(0.56f, 4.65f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 5.48f, 4.12f)
                lineToRelative(5.12f, -0.83f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.47f, -3.34f)
                lineToRelative(0.94f, -4.53f)
                lineToRelative(0.02f, -0.06f)
                arcToRelative(13.7f, 13.7f, 0f, false, true, 4.4f, -0.66f)
                curveToRelative(2.13f, 0f, 3.65f, 0.4f, 4.4f, 0.66f)
                lineToRelative(0.02f, 0.06f)
                lineToRelative(0.94f, 4.53f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.47f, 3.34f)
                lineToRelative(5.12f, 0.83f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 5.48f, -4.12f)
                lineToRelative(0.56f, -4.65f)
                verticalLineToRelative(-0.08f)
                curveToRelative(0.17f, -3.33f, -2.6f, -5.86f, -6.12f, -7.47f)
                curveTo(34.24f, 14.96f, 29.3f, 14f, 24f, 14f)
                close()
            }
        }.build()
        return _CallEnd48!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd48: ImageVector? = null
