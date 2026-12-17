package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingRetailMore20: ImageVector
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
                moveTo(7f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(2f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(4f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, -0.3f)
                horizontalLineToRelative(10.6f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.3f)
                lineToRelative(2.64f, 2.63f)
                curveToRelative(0.76f, 0.77f, 0.22f, 2.07f, -0.85f, 2.07f)
                horizontalLineTo(17f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.79f)
                arcToRelative(1.21f, 1.21f, 0f, false, true, -0.85f, -2.07f)
                lineTo(4f, 3.3f)
                close()
                moveTo(16f, 15f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
                moveToRelative(1.79f, -8f)
                curveToRelative(0.18f, 0f, 0.28f, -0.23f, 0.14f, -0.36f)
                lineTo(15.3f, 4f)
                horizontalLineTo(4.71f)
                lineTo(2.07f, 6.64f)
                arcTo(0.21f, 0.21f, 0f, false, false, 2.2f, 7f)
                horizontalLineTo(17.8f)
                close()
            }
        }.build()
        return _BuildingRetailMore20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingRetailMore20: ImageVector? = null
