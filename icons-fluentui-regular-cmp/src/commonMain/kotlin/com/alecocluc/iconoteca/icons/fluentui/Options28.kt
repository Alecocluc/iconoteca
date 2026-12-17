package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Options28: ImageVector
    get() {
        if (_Options28 != null) {
            return _Options28!!
        }
        _Options28 = ImageVector.Builder(
            name = "Options28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 17f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.67f, 3f)
                horizontalLineToRelative(11.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(13.92f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -7.34f, 0f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.83f)
                curveToRelative(0.34f, -1.71f, 1.86f, -3f, 3.67f, -3f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveToRelative(7.5f, -15f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.67f, 3f)
                horizontalLineToRelative(3.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.83f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -7.34f, 0f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(11.33f)
                curveToRelative(0.34f, -1.71f, 1.86f, -3f, 3.67f, -3f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
            }
        }.build()
        return _Options28!!
    }

@Suppress("ObjectPropertyName")
private var _Options28: ImageVector? = null
