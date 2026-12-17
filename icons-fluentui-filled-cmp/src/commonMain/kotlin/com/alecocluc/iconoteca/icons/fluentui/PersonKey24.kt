package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonKey24: ImageVector
    get() {
        if (_PersonKey24 != null) {
            return _PersonKey24!!
        }
        _PersonKey24 = ImageVector.Builder(
            name = "PersonKey24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 15.5f)
                curveToRelative(0f, -0.53f, 0.1f, -1.03f, 0.26f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(5f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveToRelative(1.4f, 1.94f, 3.57f, 3f, 6.49f, 3.2f)
                verticalLineTo(20.9f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.41f)
                lineToRelative(3.44f, -3.45f)
                arcToRelative(4.54f, 4.54f, 0f, false, true, -0.03f, -0.55f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(7.5f, 17f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -3.39f, -2.61f)
                lineTo(12.3f, 20.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.29f, 0.7f)
                verticalLineToRelative(1.59f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(0.5f, -5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _PersonKey24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonKey24: ImageVector? = null
