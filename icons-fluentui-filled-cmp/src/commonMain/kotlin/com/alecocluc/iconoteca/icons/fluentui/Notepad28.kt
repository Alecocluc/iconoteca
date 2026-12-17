package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Notepad28: ImageVector
    get() {
        if (_Notepad28 != null) {
            return _Notepad28!!
        }
        _Notepad28 = ImageVector.Builder(
            name = "Notepad28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 6.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(-4.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16f, 20.75f)
                verticalLineTo(25f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 22.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineTo(8f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(3.75f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(3.75f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(3.51f, 17.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.2f, 0.25f)
                lineToRelative(-4.81f, 4.81f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.25f, 0.2f)
                verticalLineToRelative(-4.01f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(4.01f)
                close()
                moveTo(9.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.75f)
                close()
                moveToRelative(0f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.75f)
                close()
                moveToRelative(0f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.75f)
                close()
            }
        }.build()
        return _Notepad28!!
    }

@Suppress("ObjectPropertyName")
private var _Notepad28: ImageVector? = null
