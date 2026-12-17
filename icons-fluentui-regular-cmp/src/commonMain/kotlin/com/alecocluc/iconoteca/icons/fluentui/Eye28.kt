package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eye28: ImageVector
    get() {
        if (_Eye28 != null) {
            return _Eye28!!
        }
        _Eye28 = ImageVector.Builder(
            name = "Eye28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.26f, 16f)
                close()
                moveToRelative(-0.7f, -0.52f)
                curveToRelative(0.1f, 0.32f, 0.38f, 0.52f, 0.7f, 0.52f)
                curveToRelative(0.07f, 0f, 0.14f, -0.02f, 0.22f, -0.04f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, 0.48f, -0.94f)
                curveTo(25.93f, 14.93f, 22.93f, 6f, 14f, 6f)
                curveTo(5.07f, 6f, 2.07f, 14.93f, 2.04f, 15.02f)
                curveToRelative(-0.13f, 0.39f, 0.09f, 0.81f, 0.48f, 0.94f)
                curveToRelative(0.4f, 0.13f, 0.82f, -0.09f, 0.95f, -0.48f)
                curveToRelative(0.13f, -0.4f, 2.74f, -7.98f, 10.54f, -7.98f)
                curveToRelative(7.84f, 0f, 10.43f, 7.65f, 10.54f, 7.98f)
                close()
                moveTo(10.5f, 16f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
            }
        }.build()
        return _Eye28!!
    }

@Suppress("ObjectPropertyName")
private var _Eye28: ImageVector? = null
