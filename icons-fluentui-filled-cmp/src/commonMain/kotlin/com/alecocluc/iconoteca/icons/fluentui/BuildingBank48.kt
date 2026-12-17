package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingBank48: ImageVector
    get() {
        if (_BuildingBank48 != null) {
            return _BuildingBank48!!
        }
        _BuildingBank48 = ImageVector.Builder(
            name = "BuildingBank48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.35f, 4.45f)
                curveToRelative(-0.8f, -0.6f, -1.9f, -0.6f, -2.7f, 0f)
                lineTo(6.71f, 16.35f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.05f, 3.15f)
                horizontalLineToRelative(32.48f)
                curveToRelative(1.69f, 0f, 2.4f, -2.14f, 1.05f, -3.15f)
                lineTo(25.35f, 4.45f)
                close()
                moveTo(24f, 14f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveTo(6f, 38.25f)
                curveTo(6f, 35.35f, 8.35f, 33f, 11.25f, 33f)
                horizontalLineToRelative(25.5f)
                curveToRelative(2.9f, 0f, 5.25f, 2.35f, 5.25f, 5.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(7.25f)
                curveTo(6.56f, 41f, 6f, 40.44f, 6f, 39.75f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(14f, 31f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-9.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(31f)
                close()
                moveToRelative(4f, -9.5f)
                verticalLineTo(31f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-9.5f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(8f, 0f)
                verticalLineTo(31f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-9.5f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(8f, 0f)
                verticalLineTo(31f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-9.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _BuildingBank48!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingBank48: ImageVector? = null
