package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingRetailMore24: ImageVector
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
                moveTo(6.22f, 3f)
                curveToRelative(-0.52f, 0f, -1.01f, 0.23f, -1.35f, 0.63f)
                lineTo(1.3f, 7.95f)
                curveToRelative(-0.67f, 0.82f, -0.1f, 2.05f, 0.96f, 2.05f)
                horizontalLineToRelative(19.5f)
                curveToRelative(1.05f, 0f, 1.63f, -1.23f, 0.96f, -2.05f)
                lineToRelative(-3.58f, -4.32f)
                curveToRelative(-0.33f, -0.4f, -0.83f, -0.63f, -1.35f, -0.63f)
                horizontalLineTo(6.22f)
                close()
                moveTo(3f, 11.5f)
                verticalLineToRelative(7.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(6f, 3.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(3f, 1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveToRelative(5.5f, -1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
            }
        }.build()
        return _BuildingRetailMore24!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingRetailMore24: ImageVector? = null
