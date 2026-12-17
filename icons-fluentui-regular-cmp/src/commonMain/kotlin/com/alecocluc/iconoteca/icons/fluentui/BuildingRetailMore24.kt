package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingRetailMore24: ImageVector
    get() {
        if (_BuildingRetailMore24 != null) {
            return _BuildingRetailMore24!!
        }
        _BuildingRetailMore24 = ImageVector.Builder(
            name = "BuildingRetailMore24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 16f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(5.5f, -1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(3f, 1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(4.87f, 3.63f)
                curveToRelative(0.34f, -0.4f, 0.83f, -0.63f, 1.35f, -0.63f)
                horizontalLineToRelative(11.56f)
                curveToRelative(0.52f, 0f, 1.02f, 0.23f, 1.35f, 0.63f)
                lineToRelative(3.58f, 4.32f)
                curveToRelative(0.67f, 0.82f, 0.1f, 2.05f, -0.96f, 2.05f)
                horizontalLineTo(21f)
                verticalLineToRelative(8.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.96f, -2.05f)
                lineToRelative(3.58f, -4.32f)
                close()
                moveToRelative(1.35f, 0.87f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.2f, 0.09f)
                lineTo(2.8f, 8.5f)
                horizontalLineTo(21.2f)
                lineToRelative(-3.24f, -3.91f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.19f, -0.09f)
                horizontalLineTo(6.22f)
                close()
                moveTo(4.5f, 10f)
                verticalLineToRelative(8.75f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(10f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _BuildingRetailMore24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingRetailMore24: ImageVector? = null
