package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HideSource: ImageVector
    get() {
        if (_HideSource != null) {
            return _HideSource!!
        }
        _HideSource = ImageVector.Builder(
            name = "HideSource",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.1f, 3.51f)
                curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0f, 1.42f)
                lineToRelative(1.56f, 1.56f)
                arcToRelative(9.916f, 9.916f, 0f, false, false, -1.59f, 6.69f)
                curveToRelative(0.52f, 4.54f, 4.21f, 8.23f, 8.75f, 8.75f)
                curveToRelative(2.49f, 0.29f, 4.81f, -0.34f, 6.69f, -1.59f)
                lineToRelative(1.56f, 1.56f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -1.48f, 0.41f, -2.86f, 1.12f, -4.06f)
                lineToRelative(10.94f, 10.94f)
                curveTo(14.86f, 19.59f, 13.48f, 20f, 12f, 20f)
                close()
                moveTo(7.94f, 5.12f)
                lineTo(6.49f, 3.66f)
                arcTo(9.91f, 9.91f, 0f, false, true, 12f, 2f)
                curveToRelative(5.52f, 0f, 10f, 4.48f, 10f, 10f)
                curveToRelative(0f, 2.04f, -0.61f, 3.93f, -1.66f, 5.51f)
                lineToRelative(-1.46f, -1.46f)
                arcTo(7.869f, 7.869f, 0f, false, false, 20f, 12f)
                curveToRelative(0f, -4.41f, -3.59f, -8f, -8f, -8f)
                curveToRelative(-1.48f, 0f, -2.86f, 0.41f, -4.06f, 1.12f)
                close()
            }
        }.build()
        return _HideSource!!
    }

@Suppress("ObjectPropertyName")
private var _HideSource: ImageVector? = null
