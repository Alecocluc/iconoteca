package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flow20: ImageVector
    get() {
        if (_Flow20 != null) {
            return _Flow20!!
        }
        _Flow20 = ImageVector.Builder(
            name = "Flow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-2.96f, 1.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 1f)
                horizontalLineTo(12f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 13.5f)
                horizontalLineToRelative(-0.04f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -1f)
                horizontalLineTo(8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 6.5f)
                horizontalLineToRelative(0.04f)
                close()
                moveTo(5f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _Flow20!!
    }

@Suppress("ObjectPropertyName")
private var _Flow20: ImageVector? = null
