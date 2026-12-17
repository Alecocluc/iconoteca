package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Clock48: ImageVector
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
                moveToRelative(-1.25f, 7f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(24f)
                verticalLineTo(13.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _Clock48!!
    }

@Suppress("ObjectPropertyName")
private var _Clock48: ImageVector? = null
