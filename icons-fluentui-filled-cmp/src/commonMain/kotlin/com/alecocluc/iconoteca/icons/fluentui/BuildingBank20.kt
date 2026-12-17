package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingBank20: ImageVector
    get() {
        if (_BuildingBank20 != null) {
            return _BuildingBank20!!
        }
        _BuildingBank20 = ImageVector.Builder(
            name = "BuildingBank20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.23f, 2.18f)
                arcToRelative(1.33f, 1.33f, 0f, false, true, 1.54f, 0f)
                lineToRelative(5.85f, 4.15f)
                arcTo(0.92f, 0.92f, 0f, false, true, 16.1f, 8f)
                horizontalLineTo(3.9f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -0.52f, -1.67f)
                lineToRelative(5.85f, -4.15f)
                close()
                moveToRelative(0.77f, 3.7f)
                arcToRelative(0.83f, 0.83f, 0f, true, false, 0f, -1.67f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, 0f, 1.66f)
                close()
                moveTo(4.5f, 9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(3f, 16.17f)
                curveToRelative(0f, -1.2f, 0.97f, -2.17f, 2.17f, -2.17f)
                horizontalLineToRelative(9.66f)
                curveToRelative(1.2f, 0f, 2.17f, 0.97f, 2.17f, 2.17f)
                verticalLineToRelative(0.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-0.33f)
                close()
                moveTo(15.5f, 9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-3f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-3f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _BuildingBank20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingBank20: ImageVector? = null
