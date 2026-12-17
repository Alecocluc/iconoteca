package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Agents28: ImageVector
    get() {
        if (_Agents28 != null) {
            return _Agents28!!
        }
        _Agents28 = ImageVector.Builder(
            name = "Agents28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.8f, 3f)
                arcToRelative(4.38f, 4.38f, 0f, false, false, -0.94f, 1.74f)
                lineToRelative(-4.7f, 17.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.45f, 0.39f)
                lineToRelative(4.7f, -17.32f)
                arcTo(2.89f, 2.89f, 0f, false, true, 18.09f, 3f)
                horizontalLineToRelative(0.03f)
                curveToRelative(1.16f, 0f, 2.23f, 0.62f, 2.81f, 1.63f)
                lineToRelative(4.77f, 8.25f)
                curveToRelative(0.4f, 0.7f, 0.4f, 1.55f, 0f, 2.24f)
                lineToRelative(-5.06f, 8.76f)
                curveToRelative(-0.4f, 0.7f, -1.14f, 1.12f, -1.94f, 1.12f)
                horizontalLineTo(13.2f)
                curveToRelative(0.43f, -0.49f, 0.75f, -1.08f, 0.93f, -1.74f)
                lineToRelative(4.7f, -17.31f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.45f, -0.4f)
                lineToRelative(-4.7f, 17.32f)
                arcTo(2.89f, 2.89f, 0f, false, true, 9.92f, 25f)
                horizontalLineToRelative(-0.03f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.82f, -1.63f)
                lineTo(2.3f, 15.13f)
                curveToRelative(-0.4f, -0.7f, -0.4f, -1.55f, 0f, -2.24f)
                lineToRelative(5.05f, -8.76f)
                curveTo(7.75f, 3.42f, 8.5f, 3f, 9.3f, 3f)
                horizontalLineToRelative(5.5f)
                close()
            }
        }.build()
        return _Agents28!!
    }

@Suppress("ObjectPropertyName")
private var _Agents28: ImageVector? = null
