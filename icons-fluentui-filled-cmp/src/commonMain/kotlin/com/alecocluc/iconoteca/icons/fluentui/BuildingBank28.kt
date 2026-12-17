package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingBank28: ImageVector
    get() {
        if (_BuildingBank28 != null) {
            return _BuildingBank28!!
        }
        _BuildingBank28 = ImageVector.Builder(
            name = "BuildingBank28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.11f, 2.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.78f, 0f)
                lineToRelative(9.5f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.74f, 2.7f)
                horizontalLineTo(4.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.74f, -2.7f)
                lineToRelative(9.5f, -7f)
                close()
                moveTo(14f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(5.5f, 4f)
                horizontalLineTo(22f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(-2f, 6f)
                verticalLineToRelative(-6f)
                horizontalLineTo(15f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(13f, 19f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-4.5f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineTo(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(-2.25f, 1f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 23.25f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(20.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(6.25f)
                close()
            }
        }.build()
        return _BuildingBank28!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingBank28: ImageVector? = null
