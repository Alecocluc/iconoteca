package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RectanglePortraitLocationTarget20: ImageVector
    get() {
        if (_RectanglePortraitLocationTarget20 != null) {
            return _RectanglePortraitLocationTarget20!!
        }
        _RectanglePortraitLocationTarget20 = ImageVector.Builder(
            name = "RectanglePortraitLocationTarget20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1.43f, -2.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.96f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 2.75f, -2.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.96f, 0f)
                horizontalLineTo(16f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(9.06f, 13.33f)
                arcToRelative(1f, 1f, 0f, true, true, -1.12f, -1.66f)
                arcToRelative(1f, 1f, 0f, false, true, 1.12f, 1.66f)
                close()
                moveTo(17.95f, 14f)
                horizontalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 15f, 17.95f)
                verticalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 11.05f, 15f)
                horizontalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 14f, 11.05f)
                verticalLineToRelative(-0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 17.95f, 14f)
                close()
                moveToRelative(-3.2f, 2.99f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -0.5f, -4.98f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.5f, 4.98f)
                close()
            }
        }.build()
        return _RectanglePortraitLocationTarget20!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortraitLocationTarget20: ImageVector? = null
