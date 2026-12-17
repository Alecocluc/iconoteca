package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderTopBottomThick20: ImageVector
    get() {
        if (_BorderTopBottomThick20 != null) {
            return _BorderTopBottomThick20!!
        }
        _BorderTopBottomThick20 = ImageVector.Builder(
            name = "BorderTopBottomThick20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.12f, 5.52f)
                arcTo(1f, 1f, 0f, false, true, 6f, 5f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, 0.52f)
                arcToRelative(1f, 1f, 0f, false, false, 1.84f, -0.33f)
                arcToRelative(1f, 1f, 0f, false, false, -0.22f, -0.83f)
                arcTo(3f, 3f, 0f, false, false, 14f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.5f, 1.35f)
                arcToRelative(1f, 1f, 0f, true, false, 1.62f, 1.17f)
                close()
                moveToRelative(0f, 8.96f)
                arcTo(1f, 1f, 0f, false, false, 6f, 15f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, -0.52f)
                arcToRelative(1f, 1f, 0f, false, true, 1.84f, 0.33f)
                arcToRelative(1f, 1f, 0f, false, true, -0.22f, 0.83f)
                arcTo(3f, 3f, 0f, false, true, 14f, 17f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.5f, -1.35f)
                arcToRelative(1f, 1f, 0f, true, true, 1.62f, -1.17f)
                close()
                moveTo(4f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(11f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _BorderTopBottomThick20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTopBottomThick20: ImageVector? = null
