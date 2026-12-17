package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeleteOff24: ImageVector
    get() {
        if (_DeleteOff24 != null) {
            return _DeleteOff24!!
        }
        _DeleteOff24 = ImageVector.Builder(
            name = "DeleteOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.94f, 5f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2.2f, -2.19f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.5f, 2.41f)
                horizontalLineTo(8.98f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.73f, -3.39f)
                lineTo(4.07f, 6.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.19f)
                close()
                moveTo(15f, 16.06f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineToRelative(2.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.19f)
                close()
                moveToRelative(-4.5f, -4.5f)
                lineTo(9f, 10.06f)
                verticalLineToRelative(7.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.69f)
                close()
                moveTo(15f, 9.75f)
                verticalLineToRelative(2.07f)
                lineToRelative(4.03f, 4.03f)
                lineToRelative(0.9f, -9.35f)
                horizontalLineToRelative(1.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(15.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                horizontalLineToRelative(-0.32f)
                lineToRelative(5.32f, 5.32f)
                verticalLineToRelative(-0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(14f, 5f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                close()
            }
        }.build()
        return _DeleteOff24!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteOff24: ImageVector? = null
