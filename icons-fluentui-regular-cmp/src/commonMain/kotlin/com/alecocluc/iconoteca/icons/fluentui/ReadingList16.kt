package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadingList16: ImageVector
    get() {
        if (_ReadingList16 != null) {
            return _ReadingList16!!
        }
        _ReadingList16 = ImageVector.Builder(
            name = "ReadingList16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.84f, -0.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.83f, -0.55f)
                arcTo(2f, 2f, 0f, true, false, 4.07f, 7f)
                horizontalLineToRelative(7.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, 0f)
                arcTo(1f, 1f, 0f, false, true, 3f, 5f)
                close()
                moveToRelative(4.5f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-3f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(2f, 10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _ReadingList16!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingList16: ImageVector? = null
