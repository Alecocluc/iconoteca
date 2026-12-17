package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookArrowClockwise24: ImageVector
    get() {
        if (_BookArrowClockwise24 != null) {
            return _BookArrowClockwise24!!
        }
        _BookArrowClockwise24 = ImageVector.Builder(
            name = "BookArrowClockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.33f)
                lineToRelative(-0.02f, -0.01f)
                arcTo(4.5f, 4.5f, 0f, true, false, 21.5f, 7f)
                arcTo(0.75f, 0.75f, 0f, false, true, 23f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, -2.5f, -4.87f)
                verticalLineTo(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.75f)
                close()
                moveTo(12.1f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(14.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5.69f)
                arcTo(7f, 7f, 0f, false, true, 12.1f, 2f)
                close()
            }
        }.build()
        return _BookArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _BookArrowClockwise24: ImageVector? = null
