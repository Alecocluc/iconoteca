package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Organization20: ImageVector
    get() {
        if (_Organization20 != null) {
            return _Organization20!!
        }
        _Organization20 = ImageVector.Builder(
            name = "Organization20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                arcToRelative(3f, 3f, 0f, true, true, 3.5f, 2.96f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1.04f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 0f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.04f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 0f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(7.96f)
                arcTo(3f, 3f, 0f, false, true, 7f, 5f)
                close()
            }
        }.build()
        return _Organization20!!
    }

@Suppress("ObjectPropertyName")
private var _Organization20: ImageVector? = null
