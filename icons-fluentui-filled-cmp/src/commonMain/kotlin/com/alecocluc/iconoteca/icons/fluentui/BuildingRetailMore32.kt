package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingRetailMore32: ImageVector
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
                moveTo(6.13f, 4.09f)
                arcTo(3f, 3f, 0f, false, true, 8.44f, 3f)
                horizontalLineToRelative(15.12f)
                arcToRelative(3f, 3f, 0f, false, true, 2.31f, 1.09f)
                lineToRelative(4.67f, 5.63f)
                arcTo(2f, 2f, 0f, false, true, 28.99f, 13f)
                horizontalLineTo(3.01f)
                arcToRelative(2f, 2f, 0f, false, true, -1.55f, -3.28f)
                lineTo(6.13f, 4.1f)
                close()
                moveTo(4f, 15f)
                verticalLineToRelative(10.75f)
                curveTo(4f, 27.55f, 5.46f, 29f, 7.25f, 29f)
                horizontalLineToRelative(17.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(15f)
                horizontalLineTo(4f)
                close()
                moveToRelative(8f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(4f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(8f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _BuildingRetailMore32!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingRetailMore32: ImageVector? = null
