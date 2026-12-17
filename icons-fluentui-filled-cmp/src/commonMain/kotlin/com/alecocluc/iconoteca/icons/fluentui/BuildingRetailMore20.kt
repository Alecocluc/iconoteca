package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingRetailMore20: ImageVector
    get() {
        if (_BuildingRetailMore20 != null) {
            return _BuildingRetailMore20!!
        }
        _BuildingRetailMore20 = ImageVector.Builder(
            name = "BuildingRetailMore20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, -0.3f)
                horizontalLineToRelative(10.6f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.3f)
                lineToRelative(2.64f, 2.63f)
                curveToRelative(0.76f, 0.77f, 0.22f, 2.07f, -0.85f, 2.07f)
                horizontalLineTo(2.2f)
                arcToRelative(1.21f, 1.21f, 0f, false, true, -0.85f, -2.07f)
                lineTo(4f, 3.3f)
                close()
                moveTo(17f, 9f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                close()
                moveTo(7f, 13f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _BuildingRetailMore20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingRetailMore20: ImageVector? = null
