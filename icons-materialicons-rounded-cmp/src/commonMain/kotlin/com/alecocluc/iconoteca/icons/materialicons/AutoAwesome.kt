package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AutoAwesome: ImageVector
    get() {
        if (_AutoAwesome != null) {
            return _AutoAwesome!!
        }
        _AutoAwesome = ImageVector.Builder(
            name = "AutoAwesome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.46f, 8f)
                lineToRelative(0.79f, -1.75f)
                lineTo(22f, 5.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.91f)
                lineToRelative(-1.75f, -0.79f)
                lineTo(19.46f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineToRelative(-0.79f, 1.75f)
                lineToRelative(-1.76f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.75f, 0.79f)
                lineToRelative(0.79f, 1.76f)
                curveToRelative(0.18f, 0.39f, 0.74f, 0.39f, 0.92f, 0f)
                close()
                moveTo(11.5f, 9.5f)
                lineTo(9.91f, 6f)
                curveToRelative(-0.35f, -0.78f, -1.47f, -0.78f, -1.82f, 0f)
                lineTo(6.5f, 9.5f)
                lineTo(3f, 11.09f)
                curveToRelative(-0.78f, 0.36f, -0.78f, 1.47f, 0f, 1.82f)
                lineToRelative(3.5f, 1.59f)
                lineTo(8.09f, 18f)
                curveToRelative(0.36f, 0.78f, 1.47f, 0.78f, 1.82f, 0f)
                lineToRelative(1.59f, -3.5f)
                lineToRelative(3.5f, -1.59f)
                curveToRelative(0.78f, -0.36f, 0.78f, -1.47f, 0f, -1.82f)
                lineTo(11.5f, 9.5f)
                close()
                moveToRelative(7.04f, 6.5f)
                lineToRelative(-0.79f, 1.75f)
                lineToRelative(-1.75f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.75f, 0.79f)
                lineToRelative(0.79f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0f)
                lineToRelative(0.79f, -1.75f)
                lineToRelative(1.76f, -0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.91f)
                lineToRelative(-1.75f, -0.79f)
                lineToRelative(-0.79f, -1.76f)
                arcToRelative(0.508f, 0.508f, 0f, false, false, -0.92f, 0f)
                close()
            }
        }.build()
        return _AutoAwesome!!
    }

@Suppress("ObjectPropertyName")
private var _AutoAwesome: ImageVector? = null
