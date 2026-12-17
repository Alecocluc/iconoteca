package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Agents12: ImageVector
    get() {
        if (_Agents12 != null) {
            return _Agents12!!
        }
        _Agents12 = ImageVector.Builder(
            name = "Agents12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.93f, 2f)
                curveToRelative(0.53f, 0f, 1.02f, 0.28f, 1.3f, 0.73f)
                lineToRelative(1.63f, 2.76f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.02f)
                lineToRelative(-1.78f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.86f, 0.49f)
                horizontalLineTo(6.24f)
                curveToRelative(0.18f, -0.24f, 0.32f, -0.51f, 0.4f, -0.81f)
                lineToRelative(1.6f, -5.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.97f, -0.28f)
                lineTo(5.7f, 8.91f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.39f, 10f)
                lineToRelative(-0.16f, 0.01f)
                horizontalLineToRelative(-0.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -0.73f)
                lineTo(1.15f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.02f)
                lineToRelative(1.78f, -3f)
                arcTo(1f, 1f, 0f, false, true, 3.78f, 2f)
                horizontalLineToRelative(1.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.4f, 0.81f)
                lineToRelative(-1.6f, 5.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.97f, 0.28f)
                lineTo(6.3f, 3.09f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.75f, 2f)
                horizontalLineToRelative(0.18f)
                close()
            }
        }.build()
        return _Agents12!!
    }

@Suppress("ObjectPropertyName")
private var _Agents12: ImageVector? = null
