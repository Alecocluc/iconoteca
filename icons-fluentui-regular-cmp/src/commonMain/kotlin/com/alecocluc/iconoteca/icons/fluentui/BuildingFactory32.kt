package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingFactory32: ImageVector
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
                moveTo(5.82f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 2.9f)
                lineToRelative(-0.75f, 22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3.1f)
                horizontalLineToRelative(3.86f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3.1f)
                lineToRelative(-0.75f, -22f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -2.9f)
                horizontalLineTo(5.82f)
                close()
                moveToRelative(-1f, 2.97f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.97f)
                horizontalLineToRelative(2.36f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.97f)
                lineToRelative(0.75f, 22f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1.03f)
                horizontalLineTo(5.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1.03f)
                lineToRelative(0.75f, -22f)
                close()
                moveTo(11.58f, 30f)
                horizontalLineTo(26.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, -0.7f)
                lineTo(21f, 13.58f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, -0.7f)
                lineToRelative(-6.84f, 6.83f)
                lineToRelative(0.1f, 2.73f)
                lineTo(19f, 9.41f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, 0.7f)
                lineTo(28f, 9.42f)
                verticalLineTo(26.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(26f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(28f)
                horizontalLineToRelative(-2.2f)
                arcToRelative(4f, 4f, 0f, false, true, -1.22f, 2f)
                close()
                moveTo(17f, 28f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _BuildingFactory32!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingFactory32: ImageVector? = null
