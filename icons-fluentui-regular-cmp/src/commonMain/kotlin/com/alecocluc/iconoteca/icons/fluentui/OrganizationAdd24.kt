package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OrganizationAdd24: ImageVector
    get() {
        if (_OrganizationAdd24 != null) {
            return _OrganizationAdd24!!
        }
        _OrganizationAdd24 = ImageVector.Builder(
            name = "OrganizationAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(11.75f, 2f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0.75f, 7.43f)
                verticalLineToRelative(2.07f)
                horizontalLineTo(15f)
                curveToRelative(-0.83f, 0.35f, -1.57f, 0.86f, -2.19f, 1.5f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.82f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-0.82f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineTo(11f)
                verticalLineTo(9.43f)
                arcTo(3.75f, 3.75f, 0f, false, true, 11.75f, 2f)
                close()
                moveToRelative(5.75f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(6.25f, 16f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveToRelative(5.5f, -12.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
            }
        }.build()
        return _OrganizationAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _OrganizationAdd24: ImageVector? = null
