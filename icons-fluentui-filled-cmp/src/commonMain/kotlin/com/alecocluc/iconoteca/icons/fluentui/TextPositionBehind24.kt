package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionBehind24: ImageVector
    get() {
        if (_TextPositionBehind24 != null) {
            return _TextPositionBehind24!!
        }
        _TextPositionBehind24 = ImageVector.Builder(
            name = "TextPositionBehind24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(7f, 7.25f)
                curveToRelative(0f, -0.09f, 0f, -0.17f, 0.03f, -0.25f)
                horizontalLineToRelative(2.45f)
                lineToRelative(0.02f, 0.25f)
                verticalLineToRelative(1.75f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(3.49f, -0.25f)
                lineToRelative(0.01f, 0.25f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -8.5f, 0.25f)
                verticalLineToRelative(4.75f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(11f)
                lineToRelative(0.01f, -0.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.48f, 0f)
                close()
                moveToRelative(6.01f, 2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
                moveTo(6.75f, 11f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                verticalLineTo(11f)
                close()
                moveToRelative(-4f, 7.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _TextPositionBehind24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionBehind24: ImageVector? = null
