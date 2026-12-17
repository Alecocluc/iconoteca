package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingBank24: ImageVector
    get() {
        if (_BuildingBank24 != null) {
            return _BuildingBank24!!
        }
        _BuildingBank24 = ImageVector.Builder(
            name = "BuildingBank24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.97f, 2.32f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.06f, 0f)
                lineToRelative(7.42f, 5.42f)
                curveToRelative(0.98f, 0.71f, 0.48f, 2.26f, -0.73f, 2.26f)
                horizontalLineTo(4.28f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.73f, -2.26f)
                lineToRelative(7.42f, -5.42f)
                close()
                moveTo(13f, 6.25f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveTo(11.25f, 16f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(3.75f, 0f)
                horizontalLineToRelative(-2.25f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2.25f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(0.25f, 1f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 17f, 3f, 18f, 3f, 19.25f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                close()
                moveToRelative(-11f, -1f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2.25f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _BuildingBank24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingBank24: ImageVector? = null
