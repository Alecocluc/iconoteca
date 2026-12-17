package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OrganizationHorizontal20: ImageVector
    get() {
        if (_OrganizationHorizontal20 != null) {
            return _OrganizationHorizontal20!!
        }
        _OrganizationHorizontal20 = ImageVector.Builder(
            name = "OrganizationHorizontal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(3f, 3f, 0f, false, false, 5.96f, 0.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.04f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -1f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.04f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -1f)
                horizontalLineTo(11f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(7.96f)
                arcTo(3f, 3f, 0f, false, false, 2f, 10f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(10f, 4.5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(-2f, -11f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _OrganizationHorizontal20!!
    }

@Suppress("ObjectPropertyName")
private var _OrganizationHorizontal20: ImageVector? = null
