package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderInside16: ImageVector
    get() {
        if (_BorderInside16 != null) {
            return _BorderInside16!!
        }
        _BorderInside16 = ImageVector.Builder(
            name = "BorderInside16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.36f, 3.53f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -0.22f, -1.52f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, -2.13f, 2.13f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, 1.52f, 0.22f)
                curveToRelative(0.06f, -0.43f, 0.4f, -0.77f, 0.83f, -0.83f)
                close()
                moveToRelative(-1.7f, 7.44f)
                curveToRelative(0.42f, -0.06f, 0.81f, 0.23f, 0.87f, 0.65f)
                curveToRelative(0.06f, 0.43f, 0.4f, 0.77f, 0.83f, 0.83f)
                arcToRelative(0.77f, 0.77f, 0f, true, true, -0.22f, 1.53f)
                arcToRelative(2.52f, 2.52f, 0f, false, true, -2.13f, -2.14f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 0.65f, -0.87f)
                close()
                moveToRelative(11.32f, 0.87f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -1.53f, -0.22f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.83f, 0.83f)
                arcToRelative(0.77f, 0.77f, 0f, true, false, 0.22f, 1.53f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, 2.14f, -2.14f)
                close()
                moveToRelative(-3.01f, -9.18f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 0.87f, -0.65f)
                arcToRelative(2.52f, 2.52f, 0f, false, true, 2.14f, 2.13f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -1.53f, 0.22f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.83f, -0.83f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.65f, -0.87f)
                close()
                moveTo(7.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(-4.5f, 7.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 8.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(4.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(6f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(-4.5f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _BorderInside16!!
    }

@Suppress("ObjectPropertyName")
private var _BorderInside16: ImageVector? = null
