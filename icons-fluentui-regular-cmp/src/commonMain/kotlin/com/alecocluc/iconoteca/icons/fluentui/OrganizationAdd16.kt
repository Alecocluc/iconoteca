package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OrganizationAdd16: ImageVector
    get() {
        if (_OrganizationAdd16 != null) {
            return _OrganizationAdd16!!
        }
        _OrganizationAdd16 = ImageVector.Builder(
            name = "OrganizationAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(7f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.5f, 4.95f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.84f)
                curveToRelative(-0.4f, 0.28f, -0.77f, 0.62f, -1.08f, 1f)
                horizontalLineToRelative(-2.9f)
                curveToRelative(-0.2f, 0f, -0.36f, 0.16f, -0.36f, 0.37f)
                verticalLineToRelative(1.68f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8.37f)
                curveTo(3f, 7.6f, 3.61f, 7f, 4.37f, 7f)
                horizontalLineTo(6.5f)
                verticalLineTo(5.95f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 1f)
                close()
                moveTo(3.5f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(8f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(7f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _OrganizationAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _OrganizationAdd16: ImageVector? = null
