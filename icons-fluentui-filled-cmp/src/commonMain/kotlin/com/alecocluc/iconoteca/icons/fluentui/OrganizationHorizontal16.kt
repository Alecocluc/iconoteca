package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OrganizationHorizontal16: ImageVector
    get() {
        if (_OrganizationHorizontal16 != null) {
            return _OrganizationHorizontal16!!
        }
        _OrganizationHorizontal16 = ImageVector.Builder(
            name = "OrganizationHorizontal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 2.45f, -3f)
                horizontalLineTo(7f)
                verticalLineTo(5.37f)
                curveTo(7f, 4.6f, 7.61f, 4f, 8.37f, 4f)
                horizontalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(8.37f)
                curveToRelative(-0.2f, 0f, -0.37f, 0.16f, -0.37f, 0.37f)
                verticalLineToRelative(5.26f)
                curveToRelative(0f, 0.2f, 0.16f, 0.37f, 0.37f, 0.37f)
                horizontalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(8.37f)
                curveTo(7.6f, 12f, 7f, 11.39f, 7f, 10.63f)
                verticalLineTo(8.5f)
                horizontalLineTo(5.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, 2f)
                close()
            }
        }.build()
        return _OrganizationHorizontal16!!
    }

@Suppress("ObjectPropertyName")
private var _OrganizationHorizontal16: ImageVector? = null
