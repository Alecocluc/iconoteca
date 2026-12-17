package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Branch24: ImageVector
    get() {
        if (_Branch24 != null) {
            return _Branch24!!
        }
        _Branch24 = ImageVector.Builder(
            name = "Branch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 4.49f, 3.36f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5.26f, 3.89f)
                horizontalLineToRelative(0.33f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-0.33f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, -5.5f, -2.67f)
                verticalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(8.92f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 5.5f)
                close()
                moveToRelative(3.5f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(0f, 13f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(8f, -3f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
            }
        }.build()
        return _Branch24!!
    }

@Suppress("ObjectPropertyName")
private var _Branch24: ImageVector? = null
