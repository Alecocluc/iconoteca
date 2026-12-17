package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderNone16: ImageVector
    get() {
        if (_BorderNone16 != null) {
            return _BorderNone16!!
        }
        _BorderNone16 = ImageVector.Builder(
            name = "BorderNone16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.01f, 2.66f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.65f, 0.87f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.83f, 0.83f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -1.52f, -0.22f)
                arcToRelative(2.52f, 2.52f, 0f, false, true, 2.13f, -2.13f)
                curveToRelative(0.42f, -0.06f, 0.81f, 0.23f, 0.87f, 0.65f)
                close()
                moveToRelative(-1.48f, 8.96f)
                arcToRelative(0.77f, 0.77f, 0f, true, false, -1.52f, 0.22f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, 2.13f, 2.14f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, 0.22f, -1.53f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.83f, -0.83f)
                close()
                moveToRelative(9.8f, -0.65f)
                curveToRelative(0.41f, 0.06f, 0.7f, 0.45f, 0.65f, 0.87f)
                arcToRelative(2.52f, 2.52f, 0f, false, true, -2.14f, 2.14f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.22f, -1.53f)
                curveToRelative(0.43f, -0.06f, 0.77f, -0.4f, 0.83f, -0.83f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 0.87f, -0.65f)
                close()
                moveToRelative(-1.49f, -8.96f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -0.22f, 1.52f)
                curveToRelative(0.43f, 0.06f, 0.77f, 0.4f, 0.83f, 0.83f)
                arcToRelative(0.77f, 0.77f, 0f, true, false, 1.53f, -0.22f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, -2.14f, -2.13f)
                close()
                moveToRelative(-5.34f, 0.74f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(-4.5f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(4.5f, 4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(6f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _BorderNone16!!
    }

@Suppress("ObjectPropertyName")
private var _BorderNone16: ImageVector? = null
