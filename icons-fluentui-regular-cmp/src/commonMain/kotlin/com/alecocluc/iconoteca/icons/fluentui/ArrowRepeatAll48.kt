package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRepeatAll48: ImageVector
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
                moveTo(29.12f, 5.35f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.74f, 1.8f)
                lineToRelative(4.01f, 3.86f)
                lineTo(31f, 11f)
                horizontalLineTo(17f)
                arcToRelative(13f, 13f, 0f, false, false, -9.77f, 21.58f)
                arcTo(1.25f, 1.25f, 0f, false, false, 9.17f, 31f)
                verticalLineToRelative(-0.01f)
                arcTo(10.46f, 10.46f, 0f, false, true, 6.5f, 24f)
                curveToRelative(-0.01f, -5.8f, 4.7f, -10.5f, 10.49f, -10.5f)
                horizontalLineToRelative(14f)
                curveToRelative(0.3f, 0f, 0.58f, 0.01f, 0.87f, 0.04f)
                lineToRelative(-4.49f, 4.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.74f, 1.81f)
                lineToRelative(6.5f, -6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -1.8f)
                lineToRelative(-6.5f, -6.25f)
                close()
                moveToRelative(-10.24f, 37.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.74f, -1.8f)
                lineToRelative(-4.01f, -3.86f)
                lineToRelative(0.39f, 0.01f)
                horizontalLineToRelative(14f)
                arcToRelative(13f, 13f, 0f, false, false, 9.77f, -21.58f)
                arcTo(1.25f, 1.25f, 0f, false, false, 38.83f, 17f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.11f, 0.12f)
                arcTo(10.5f, 10.5f, 0f, false, true, 31f, 34.5f)
                horizontalLineTo(17f)
                curveToRelative(-0.3f, 0f, -0.58f, -0.01f, -0.87f, -0.04f)
                lineToRelative(4.49f, -4.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.74f, -1.81f)
                lineToRelative(-6.5f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.8f)
                lineToRelative(6.5f, 6.25f)
                close()
            }
        }.build()
        return _ArrowRepeatAll48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll48: ImageVector? = null
