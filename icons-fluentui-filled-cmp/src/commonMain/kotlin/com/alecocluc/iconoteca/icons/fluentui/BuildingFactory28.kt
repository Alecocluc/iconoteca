package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingFactory28: ImageVector
    get() {
        if (_BuildingFactory28 != null) {
            return _BuildingFactory28!!
        }
        _BuildingFactory28 = ImageVector.Builder(
            name = "BuildingFactory28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.94f, 4.15f)
                arcTo(2.25f, 2.25f, 0f, false, true, 5.19f, 2f)
                horizontalLineToRelative(2.13f)
                curveToRelative(1.2f, 0f, 2.19f, 0.95f, 2.24f, 2.15f)
                lineToRelative(0.87f, 19.5f)
                arcTo(2.25f, 2.25f, 0f, false, true, 8.18f, 26f)
                horizontalLineTo(4.32f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.25f, -2.35f)
                lineToRelative(0.87f, -19.5f)
                close()
                moveTo(10.53f, 26f)
                curveToRelative(0.59f, -0.62f, 0.94f, -1.47f, 0.9f, -2.4f)
                lineToRelative(-0.54f, -12.1f)
                lineToRelative(5.86f, -5.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.25f, 0.55f)
                verticalLineToRelative(5.56f)
                lineToRelative(6.75f, -6.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.25f, 0.56f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23.25f, 26f)
                horizontalLineTo(10.53f)
                close()
                moveTo(22f, 24.5f)
                verticalLineToRelative(-6.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(6.25f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _BuildingFactory28!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory28: ImageVector? = null
