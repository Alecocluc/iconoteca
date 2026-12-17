package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Agents28: ImageVector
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
                moveTo(9.3f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.38f)
                lineTo(3.6f, 13.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.74f)
                lineToRelative(4.89f, 8.47f)
                arcToRelative(1.32f, 1.32f, 0f, false, false, 2.42f, -0.32f)
                lineToRelative(4.73f, -17.44f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, 5.17f, -0.67f)
                lineToRelative(4.89f, 8.46f)
                curveToRelative(0.4f, 0.7f, 0.4f, 1.56f, 0f, 2.26f)
                lineToRelative(-5.05f, 8.74f)
                curveToRelative(-0.4f, 0.7f, -1.15f, 1.13f, -1.95f, 1.13f)
                horizontalLineToRelative(-3.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.95f)
                curveToRelative(0.27f, 0f, 0.51f, -0.14f, 0.65f, -0.38f)
                lineToRelative(5.05f, -8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -0.74f)
                lineTo(19.5f, 5.15f)
                arcToRelative(1.32f, 1.32f, 0f, false, false, -2.42f, 0.32f)
                lineToRelative(-4.73f, 17.44f)
                arcToRelative(2.82f, 2.82f, 0f, false, true, -5.17f, 0.67f)
                lineTo(2.3f, 15.13f)
                curveToRelative(-0.4f, -0.7f, -0.4f, -1.56f, 0f, -2.26f)
                lineToRelative(5.05f, -8.74f)
                curveTo(7.75f, 3.42f, 8.5f, 3f, 9.3f, 3f)
                horizontalLineToRelative(3.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(9.3f)
                close()
            }
        }.build()
        return _Agents28!!
    }

@Suppress("ObjectPropertyName")
private var _Agents28: ImageVector? = null
