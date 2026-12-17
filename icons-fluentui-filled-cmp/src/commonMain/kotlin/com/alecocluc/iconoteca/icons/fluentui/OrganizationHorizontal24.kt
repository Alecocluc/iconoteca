package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OrganizationHorizontal24: ImageVector
    get() {
        if (_OrganizationHorizontal24 != null) {
            return _OrganizationHorizontal24!!
        }
        _OrganizationHorizontal24 = ImageVector.Builder(
            name = "OrganizationHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 16f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 3.68f, -4.5f)
                horizontalLineToRelative(2.07f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(0.82f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-0.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.41f, 0.33f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.82f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-0.82f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(13f)
                horizontalLineTo(9.43f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.68f, 3f)
                close()
            }
        }.build()
        return _OrganizationHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _OrganizationHorizontal24: ImageVector? = null
