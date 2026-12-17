package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BorderBottomDouble20: ImageVector
    get() {
        if (_BorderBottomDouble20 != null) {
            return _BorderBottomDouble20!!
        }
        _BorderBottomDouble20 = ImageVector.Builder(
            name = "BorderBottomDouble20",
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
                moveToRelative(-2.55f, 0.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.88f, 0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.58f)
                arcToRelative(3f, 3f, 0f, false, true, 1.77f, -1.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.5f, 1.41f)
                close()
                moveToRelative(9.95f, 0.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.94f, -0.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.58f, -1.38f)
                arcToRelative(3f, 3f, 0f, false, true, 1.78f, 1.77f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.41f, 0.49f)
                close()
                moveTo(3.75f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(11.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(-12.5f, 6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(3.75f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _BorderBottomDouble20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderBottomDouble20: ImageVector? = null
