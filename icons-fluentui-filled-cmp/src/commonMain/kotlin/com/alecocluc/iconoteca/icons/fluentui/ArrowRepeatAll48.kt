package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRepeatAll48: ImageVector
    get() {
        if (_ArrowRepeatAll48 != null) {
            return _ArrowRepeatAll48!!
        }
        _ArrowRepeatAll48 = ImageVector.Builder(
            name = "ArrowRepeatAll48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.56f, 5.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineTo(30.88f, 11f)
                horizontalLineTo(17f)
                arcToRelative(13f, 13f, 0f, false, false, -9.67f, 21.69f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.28f, -1.95f)
                arcTo(10f, 10f, 0f, false, true, 17f, 14f)
                horizontalLineToRelative(13.87f)
                lineToRelative(-3.44f, 3.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(6f, -6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-6f, -6f)
                close()
                moveTo(18.44f, 42.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, -2.12f)
                lineTo(17.12f, 37f)
                horizontalLineTo(31f)
                arcToRelative(13f, 13f, 0f, false, false, 9.67f, -21.69f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.28f, 1.95f)
                arcTo(10f, 10f, 0f, false, true, 31f, 34f)
                horizontalLineTo(17.13f)
                lineToRelative(3.44f, -3.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineToRelative(-6f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(6f, 6f)
                close()
            }
        }.build()
        return _ArrowRepeatAll48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll48: ImageVector? = null
