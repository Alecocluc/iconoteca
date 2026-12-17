package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PollHorizontal24: ImageVector
    get() {
        if (_PollHorizontal24 != null) {
            return _PollHorizontal24!!
        }
        _PollHorizontal24 = ImageVector.Builder(
            name = "PollHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 11.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineTo(4.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, -5.5f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 11.75f)
                close()
                moveToRelative(-5f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, -5.5f)
                horizontalLineToRelative(9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17f, 18.75f)
                close()
                moveToRelative(-5f, -14f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9.25f, 7.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, -5.5f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 12f, 4.75f)
                close()
                moveToRelative(8.5f, 7f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
                moveToRelative(-5f, 7f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
                moveToRelative(-5f, -14f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _PollHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _PollHorizontal24: ImageVector? = null
