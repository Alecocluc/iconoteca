package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingMosque32: ImageVector
    get() {
        if (_BuildingMosque32 != null) {
            return _BuildingMosque32!!
        }
        _BuildingMosque32 = ImageVector.Builder(
            name = "BuildingMosque32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(28f, 7.5f)
                arcTo(1.25f, 1.25f, 0f, true, false, 28f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(15.6f, 5.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.8f, 0f)
                horizontalLineToRelative(0.01f)
                arcToRelative(10f, 10f, 0f, false, true, 0.35f, 0.16f)
                arcToRelative(24.16f, 24.16f, 0f, false, true, 3.58f, 2.14f)
                curveToRelative(0.97f, 0.7f, 2f, 1.58f, 2.78f, 2.57f)
                arcToRelative(5.8f, 5.8f, 0f, false, true, 1.38f, 3.54f)
                curveToRelative(0f, 1.25f, -0.27f, 2.43f, -0.75f, 3.5f)
                horizontalLineTo(27f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(3.25f)
                arcToRelative(8.47f, 8.47f, 0f, false, true, -0.75f, -3.5f)
                curveToRelative(0f, -1.34f, 0.6f, -2.54f, 1.38f, -3.54f)
                curveToRelative(0.79f, -1f, 1.8f, -1.87f, 2.78f, -2.57f)
                arcToRelative(24.55f, 24.55f, 0f, false, true, 3.93f, -2.3f)
                close()
            }
        }.build()
        return _BuildingMosque32!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingMosque32: ImageVector? = null
