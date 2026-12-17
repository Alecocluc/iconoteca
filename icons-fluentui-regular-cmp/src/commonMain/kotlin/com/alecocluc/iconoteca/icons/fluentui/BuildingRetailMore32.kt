package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingRetailMore32: ImageVector
    get() {
        if (_BuildingRetailMore32 != null) {
            return _BuildingRetailMore32!!
        }
        _BuildingRetailMore32 = ImageVector.Builder(
            name = "BuildingRetailMore32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 22f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(8f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(4f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(6.13f, 4.09f)
                arcTo(3f, 3f, 0f, false, true, 8.44f, 3f)
                horizontalLineToRelative(15.12f)
                arcToRelative(3f, 3f, 0f, false, true, 2.31f, 1.09f)
                lineToRelative(4.67f, 5.63f)
                arcTo(2f, 2f, 0f, false, true, 28.99f, 13f)
                horizontalLineTo(28f)
                verticalLineToRelative(12.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 25.75f)
                verticalLineTo(13f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -1.54f, -3.28f)
                lineTo(6.13f, 4.1f)
                close()
                moveTo(6f, 13f)
                verticalLineToRelative(12.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(13f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2.44f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, -0.77f, 0.36f)
                lineTo(3.01f, 11f)
                horizontalLineToRelative(25.98f)
                lineToRelative(-4.66f, -5.64f)
                arcToRelative(1f, 1f, 0f, false, false, -0.77f, -0.36f)
                horizontalLineTo(8.44f)
                close()
            }
        }.build()
        return _BuildingRetailMore32!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingRetailMore32: ImageVector? = null
