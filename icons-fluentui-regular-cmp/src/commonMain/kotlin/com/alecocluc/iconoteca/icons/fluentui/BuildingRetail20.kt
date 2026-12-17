package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BuildingRetail20: ImageVector
    get() {
        if (_BuildingRetail20 != null) {
            return _BuildingRetail20!!
        }
        _BuildingRetail20 = ImageVector.Builder(
            name = "BuildingRetail20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0.5f, 3f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0.5f, 2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(2f, 4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.5f, 2.91f)
                verticalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(5.91f)
                curveToRelative(-0.58f, -0.2f, -1f, -0.76f, -1f, -1.41f)
                close()
                moveTo(3.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(4f, 6f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2f, 10f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _BuildingRetail20!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingRetail20: ImageVector? = null
