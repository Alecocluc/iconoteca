package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Wand48: ImageVector
    get() {
        if (_Wand48 != null) {
            return _Wand48!!
        }
        _Wand48 = ImageVector.Builder(
            name = "Wand48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(39f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(-24f, 4f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.75f)
                close()
                moveTo(33.75f, 30f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(33f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(35f)
                verticalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(35.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(-1.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(-1.14f, -14.6f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -6.72f, 0f)
                lineToRelative(-1.36f, 1.36f)
                lineToRelative(6.72f, 6.72f)
                lineToRelative(1.36f, -1.36f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 0f, -6.72f)
                close()
                moveToRelative(-3.13f, 9.85f)
                lineToRelative(-6.72f, -6.72f)
                lineTo(5.4f, 35.9f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 6.71f, 6.72f)
                lineToRelative(17.37f, -17.37f)
                close()
            }
        }.build()
        return _Wand48!!
    }

@Suppress("ObjectPropertyName")
private var _Wand48: ImageVector? = null
