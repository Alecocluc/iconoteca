package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingFactory32: ImageVector
    get() {
        if (_BuildingFactory32 != null) {
            return _BuildingFactory32!!
        }
        _BuildingFactory32 = ImageVector.Builder(
            name = "BuildingFactory32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.82f, 4.9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -2.9f)
                horizontalLineToRelative(2.36f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 2.9f)
                lineToRelative(0.75f, 22f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3.1f)
                horizontalLineTo(5.07f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3.1f)
                lineToRelative(0.75f, -22f)
                close()
                moveTo(11.58f, 30f)
                curveToRelative(0.86f, -0.76f, 1.4f, -1.9f, 1.35f, -3.14f)
                lineToRelative(-0.47f, -13.73f)
                lineToRelative(6.83f, -6.84f)
                arcTo(1f, 1f, 0f, false, true, 21f, 7f)
                verticalLineToRelative(6.59f)
                lineToRelative(7.3f, -7.3f)
                arcTo(1f, 1f, 0f, false, true, 30f, 7f)
                verticalLineToRelative(19.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.48f, 3.5f)
                horizontalLineTo(11.58f)
                close()
                moveTo(25f, 20.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(28f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _BuildingFactory32!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory32: ImageVector? = null
