package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentRibbon48: ImageVector
    get() {
        if (_DocumentRibbon48 != null) {
            return _DocumentRibbon48!!
        }
        _DocumentRibbon48 = ImageVector.Builder(
            name = "DocumentRibbon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 44.96f)
                curveToRelative(0f, 0.85f, -0.96f, 1.34f, -1.65f, 0.84f)
                lineTo(11.5f, 43f)
                lineToRelative(-3.85f, 2.8f)
                curveToRelative(-0.69f, 0.5f, -1.65f, 0f, -1.65f, -0.84f)
                verticalLineToRelative(-6.71f)
                arcToRelative(9.49f, 9.49f, 0f, false, false, 11f, 0f)
                verticalLineToRelative(6.7f)
                close()
                moveToRelative(7f, -29.71f)
                arcTo(3.75f, 3.75f, 0f, false, false, 27.75f, 19f)
                horizontalLineTo(40f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(19f)
                verticalLineToRelative(-7.67f)
                arcTo(9.5f, 9.5f, 0f, false, false, 8f, 21.66f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(11.25f)
                close()
                moveTo(11.5f, 23f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(27.96f, -6.5f)
                horizontalLineTo(27.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.46f)
                lineTo(39.46f, 16.5f)
                close()
            }
        }.build()
        return _DocumentRibbon48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon48: ImageVector? = null
