package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clock48: ImageVector
    get() {
        if (_Clock48 != null) {
            return _Clock48!!
        }
        _Clock48 = ImageVector.Builder(
            name = "Clock48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 5f)
                arcToRelative(19f, 19f, 0f, true, true, 0f, 38f)
                arcToRelative(19f, 19f, 0f, false, true, 0f, -38f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(16.5f, 16.5f, 0f, true, false, 0f, 33f)
                arcToRelative(16.5f, 16.5f, 0f, false, false, 0f, -33f)
                close()
                moveTo(22.75f, 12f)
                curveToRelative(0.65f, 0f, 1.18f, 0.5f, 1.24f, 1.12f)
                lineToRelative(0.01f, 0.13f)
                verticalLineTo(24f)
                horizontalLineToRelative(6.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.13f, 2.5f)
                horizontalLineToRelative(-8.13f)
                curveToRelative(-0.65f, 0f, -1.18f, -0.5f, -1.24f, -1.12f)
                lineToRelative(-0.01f, -0.13f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _Clock48!!
    }

@Suppress("ObjectPropertyName")
private var _Clock48: ImageVector? = null
