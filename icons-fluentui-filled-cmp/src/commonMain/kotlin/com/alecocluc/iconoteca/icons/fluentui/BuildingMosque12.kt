package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingMosque12: ImageVector
    get() {
        if (_BuildingMosque12 != null) {
            return _BuildingMosque12!!
        }
        _BuildingMosque12 = ImageVector.Builder(
            name = "BuildingMosque12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.25f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(8.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-9f, 0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.17f)
                arcTo(3f, 3f, 0f, false, true, 3f, 5f)
                curveToRelative(0f, -0.5f, 0.22f, -0.93f, 0.5f, -1.28f)
                curveToRelative(0.27f, -0.35f, 0.62f, -0.65f, 0.96f, -0.9f)
                arcToRelative(8.35f, 8.35f, 0f, false, true, 1.3f, -0.76f)
                lineToRelative(0.03f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, 0f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.03f, 0.01f)
                arcToRelative(5.76f, 5.76f, 0f, false, true, 0.39f, 0.2f)
                curveToRelative(0.25f, 0.13f, 0.58f, 0.32f, 0.91f, 0.57f)
                curveToRelative(0.34f, 0.24f, 0.69f, 0.54f, 0.96f, 0.89f)
                curveToRelative(0.28f, 0.35f, 0.5f, 0.78f, 0.5f, 1.28f)
                arcToRelative(3f, 3f, 0f, false, true, -0.17f, 1f)
                horizontalLineTo(10f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _BuildingMosque12!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingMosque12: ImageVector? = null
