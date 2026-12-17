package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookArrowClockwise24: ImageVector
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
                moveTo(21.25f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.63f)
                arcTo(6f, 6f, 0f, true, false, 23f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -1.67f, -3.5f)
                horizontalLineTo(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.75f)
                close()
                moveTo(6.5f, 2f)
                horizontalLineToRelative(5.6f)
                curveToRelative(-0.45f, 0.44f, -0.84f, 0.95f, -1.16f, 1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineTo(18f)
                horizontalLineTo(19f)
                verticalLineToRelative(-4.29f)
                arcToRelative(6.96f, 6.96f, 0f, false, false, 1.5f, -0.65f)
                verticalLineToRelative(5.69f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                close()
            }
        }.build()
        return _BookArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _BookArrowClockwise24: ImageVector? = null
