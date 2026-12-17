package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SearchSquare16: ImageVector
    get() {
        if (_SearchSquare16 != null) {
            return _SearchSquare16!!
        }
        _SearchSquare16 = ImageVector.Builder(
            name = "SearchSquare16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(5f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 1.74f, 5.45f)
                lineToRelative(2.4f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-2.4f, -2.41f)
                arcTo(3f, 3f, 0f, false, false, 7f, 4f)
                close()
            }
        }.build()
        return _SearchSquare16!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSquare16: ImageVector? = null
