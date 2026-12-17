package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderTopBottomThick24: ImageVector
    get() {
        if (_BorderTopBottomThick24 != null) {
            return _BorderTopBottomThick24!!
        }
        _BorderTopBottomThick24 = ImageVector.Builder(
            name = "BorderTopBottomThick24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0.5f, 6.25f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineTo(18f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, 3f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                close()
                moveTo(20f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _BorderTopBottomThick24!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTopBottomThick24: ImageVector? = null
