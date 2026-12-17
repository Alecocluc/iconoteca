package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionFront20: ImageVector
    get() {
        if (_TextPositionFront20 != null) {
            return _TextPositionFront20!!
        }
        _TextPositionFront20 = ImageVector.Builder(
            name = "TextPositionFront20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(10f, 6.25f)
                curveToRelative(-0.98f, 0f, -1.81f, 0.63f, -2.12f, 1.5f)
                horizontalLineTo(6.33f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 7.35f, 0f)
                horizontalLineToRelative(-1.56f)
                arcTo(2.25f, 2.25f, 0f, false, false, 10f, 6.25f)
                close()
                moveToRelative(-3.75f, 5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.25f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.25f)
                close()
                moveTo(3.5f, 14.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
            }
        }.build()
        return _TextPositionFront20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionFront20: ImageVector? = null
