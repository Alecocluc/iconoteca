package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Step24: ImageVector
    get() {
        if (_Step24 != null) {
            return _Step24!!
        }
        _Step24 = ImageVector.Builder(
            name = "Step24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 2f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(8f)
                horizontalLineTo(9.25f)
                curveTo(8.56f, 8f, 8f, 8.56f, 8f, 9.25f)
                verticalLineToRelative(5.25f)
                horizontalLineTo(3.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(3.25f)
                curveTo(22f, 2.56f, 21.44f, 2f, 20.75f, 2f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Step24!!
    }

@Suppress("ObjectPropertyName")
private var _Step24: ImageVector? = null
