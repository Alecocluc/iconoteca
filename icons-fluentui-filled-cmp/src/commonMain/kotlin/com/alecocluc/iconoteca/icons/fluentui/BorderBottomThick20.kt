package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderBottomThick20: ImageVector
    get() {
        if (_BorderBottomThick20 != null) {
            return _BorderBottomThick20!!
        }
        _BorderBottomThick20 = ImageVector.Builder(
            name = "BorderBottomThick20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(-4.64f, 0.5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.16f, 1.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.4f, 0.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, -0.33f)
                arcToRelative(1f, 1f, 0f, false, true, 0.22f, -0.83f)
                curveToRelative(0.22f, -0.35f, 0.51f, -0.64f, 0.85f, -0.87f)
                close()
                moveTo(6f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, -0.52f)
                arcToRelative(1f, 1f, 0f, false, false, -1.84f, 0.33f)
                arcToRelative(1f, 1f, 0f, false, false, 0.22f, 0.83f)
                arcTo(3f, 3f, 0f, false, false, 6f, 17f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 2.5f, -1.35f)
                arcToRelative(1f, 1f, 0f, true, false, -1.62f, -1.17f)
                arcTo(1f, 1f, 0f, false, true, 14f, 15f)
                horizontalLineTo(6f)
                close()
                moveToRelative(9.64f, -11.5f)
                arcToRelative(1f, 1f, 0f, true, false, -1.16f, 1.62f)
                curveToRelative(0.17f, 0.1f, 0.3f, 0.23f, 0.4f, 0.4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.84f, -0.33f)
                arcToRelative(1f, 1f, 0f, false, false, -0.22f, -0.83f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, -0.85f, -0.87f)
                close()
                moveTo(4f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(11f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _BorderBottomThick20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderBottomThick20: ImageVector? = null
