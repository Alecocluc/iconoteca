package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldError28: ImageVector
    get() {
        if (_ShieldError28 != null) {
            return _ShieldError28!!
        }
        _ShieldError28 = ImageVector.Builder(
            name = "ShieldError28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.56f, 2.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.88f, 0f)
                arcToRelative(20.3f, 20.3f, 0f, false, false, 3.9f, 2.04f)
                curveToRelative(1.8f, 0.73f, 3.92f, 1.32f, 5.9f, 1.32f)
                curveToRelative(0.42f, 0f, 0.76f, 0.34f, 0.76f, 0.75f)
                verticalLineTo(14f)
                curveToRelative(0f, 3.03f, -1.7f, 5.84f, -3.84f, 7.95f)
                curveToRelative(-2.13f, 2.1f, -4.83f, 3.64f, -7.03f, 4.03f)
                lineTo(14f, 26f)
                lineToRelative(-0.13f, -0.02f)
                curveToRelative(-2.2f, -0.39f, -4.9f, -1.92f, -7.03f, -4.03f)
                curveTo(4.7f, 19.85f, 3f, 17.03f, 3f, 14f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2f, 0f, 4.1f, -0.59f, 5.91f, -1.32f)
                curveToRelative(1.81f, -0.73f, 3.26f, -1.57f, 3.9f, -2.04f)
                close()
                moveTo(14f, 18.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveTo(14f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-9f)
                arcTo(0.75f, 0.75f, 0f, false, false, 14f, 7f)
                close()
            }
        }.build()
        return _ShieldError28!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError28: ImageVector? = null
