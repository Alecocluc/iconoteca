package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OrganizationHorizontal16: ImageVector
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
                moveTo(1f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.95f, 0.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.13f)
                curveTo(7f, 11.4f, 7.61f, 12f, 8.37f, 12f)
                horizontalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(8.37f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.37f, -0.37f)
                verticalLineTo(5.37f)
                curveToRelative(0f, -0.2f, 0.16f, -0.37f, 0.37f, -0.37f)
                horizontalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(8.37f)
                curveTo(7.6f, 4f, 7f, 4.61f, 7f, 5.37f)
                verticalLineTo(7.5f)
                horizontalLineTo(5.95f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 8f)
                close()
                moveToRelative(2.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(9f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(11f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
            }
        }.build()
        return _OrganizationHorizontal16!!
    }

@Suppress("ObjectPropertyName")
private var _OrganizationHorizontal16: ImageVector? = null
