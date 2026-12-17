package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Notepad48: ImageVector
    get() {
        if (_Notepad48 != null) {
            return _Notepad48!!
        }
        _Notepad48 = ImageVector.Builder(
            name = "Notepad48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(31.75f, 4f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.75f)
                curveTo(37.1f, 7f, 39f, 8.9f, 39f, 11.25f)
                verticalLineTo(31f)
                horizontalLineToRelative(-7.75f)
                arcTo(4.25f, 4.25f, 0f, false, false, 27f, 35.25f)
                verticalLineTo(43f)
                horizontalLineTo(13.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 9f, 38.75f)
                verticalLineToRelative(-27.5f)
                curveTo(9f, 8.9f, 10.9f, 7f, 13.25f, 7f)
                horizontalLineTo(15f)
                verticalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(5.25f)
                verticalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(5.25f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(7.05f, 29.5f)
                curveToRelative(-0.1f, 0.25f, -0.26f, 0.48f, -0.46f, 0.68f)
                lineToRelative(-8.16f, 8.16f)
                curveToRelative(-0.2f, 0.2f, -0.43f, 0.35f, -0.68f, 0.46f)
                verticalLineToRelative(-7.55f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.55f)
                close()
                moveTo(17.25f, 31f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineToRelative(-5.63f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-13.5f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-13.5f)
                close()
            }
        }.build()
        return _Notepad48!!
    }

@Suppress("ObjectPropertyName")
private var _Notepad48: ImageVector? = null
