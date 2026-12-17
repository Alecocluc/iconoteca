package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleMoney24: ImageVector
    get() {
        if (_PeopleMoney24 != null) {
            return _PeopleMoney24!!
        }
        _PeopleMoney24 = ImageVector.Builder(
            name = "PeopleMoney24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveTo(4.25f, 13f)
                curveTo(3.01f, 13f, 2f, 14f, 2f, 15.25f)
                verticalLineToRelative(0.25f)
                reflectiveCurveTo(2f, 20f, 8f, 20f)
                curveToRelative(1.24f, 0f, 2.22f, -0.2f, 3f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.6f, -2.33f)
                curveToRelative(-0.26f, -0.11f, -0.55f, -0.17f, -0.85f, -0.17f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(12f, 15.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(1f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(9f, 1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(-2f, 3f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(-7f, -2f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(4.5f, 1.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
            }
        }.build()
        return _PeopleMoney24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleMoney24: ImageVector? = null
