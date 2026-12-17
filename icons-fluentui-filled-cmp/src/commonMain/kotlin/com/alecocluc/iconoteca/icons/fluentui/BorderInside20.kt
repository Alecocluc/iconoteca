package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderInside20: ImageVector
    get() {
        if (_BorderInside20 != null) {
            return _BorderInside20!!
        }
        _BorderInside20 = ImageVector.Builder(
            name = "BorderInside20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 3.75f)
                close()
                moveToRelative(0f, 12.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(4.6f, 5.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.94f, -0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.58f, -1.38f)
                arcToRelative(3f, 3f, 0f, false, false, -1.77f, 1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.41f, 0.49f)
                close()
                moveToRelative(9.95f, -0.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.88f, 0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.38f, -0.58f)
                arcToRelative(3f, 3f, 0f, false, false, -1.77f, -1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.5f, 1.41f)
                close()
                moveTo(3f, 11.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(13.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveTo(4.6f, 14.55f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.94f, 0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, 1.38f)
                arcToRelative(3f, 3f, 0f, false, true, -1.77f, -1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.41f, -0.49f)
                close()
                moveToRelative(9.95f, 0.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.88f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.38f, 0.58f)
                arcToRelative(3f, 3f, 0f, false, true, -1.77f, 1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.5f, -1.41f)
                close()
                moveToRelative(-3.8f, -9.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _BorderInside20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderInside20: ImageVector? = null
