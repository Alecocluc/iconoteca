package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShieldTask28: ImageVector
    get() {
        if (_ShieldTask28 != null) {
            return _ShieldTask28!!
        }
        _ShieldTask28 = ImageVector.Builder(
            name = "ShieldTask28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.44f, 2.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.88f, 0f)
                arcToRelative(20.3f, 20.3f, 0f, false, true, -3.9f, 2.04f)
                arcTo(16.4f, 16.4f, 0f, false, true, 3.75f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(14f)
                curveToRelative(0f, 3.03f, 1.7f, 5.84f, 3.84f, 7.95f)
                curveToRelative(2.13f, 2.1f, 4.82f, 3.64f, 7.03f, 4.03f)
                lineTo(14f, 26f)
                lineToRelative(0.13f, -0.02f)
                curveToRelative(2.2f, -0.39f, 4.9f, -1.92f, 7.03f, -4.03f)
                curveTo(23.3f, 19.85f, 25f, 17.03f, 25f, 14f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                curveToRelative(-2f, 0f, -4.1f, -0.59f, -5.91f, -1.32f)
                arcToRelative(20.3f, 20.3f, 0f, false, true, -3.9f, -2.04f)
                close()
                moveToRelative(5.33f, 8.15f)
                lineToRelative(-7.75f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.02f, 0.02f)
                lineToRelative(-2.75f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, -1.12f)
                lineToRelative(2.23f, 2.03f)
                lineToRelative(7.25f, -7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 1.07f)
                close()
            }
        }.build()
        return _ShieldTask28!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldTask28: ImageVector? = null
