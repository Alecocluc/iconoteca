package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SkipForwardTab24: ImageVector
    get() {
        if (_SkipForwardTab24 != null) {
            return _SkipForwardTab24!!
        }
        _SkipForwardTab24 = ImageVector.Builder(
            name = "SkipForwardTab24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3.25f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2.73f)
                arcToRelative(9.52f, 9.52f, 0f, false, false, -3.95f, -2.46f)
                arcToRelative(11.44f, 11.44f, 0f, false, false, -13.18f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.76f, 0.96f)
                arcToRelative(9.44f, 9.44f, 0f, false, true, 10.83f, -4.05f)
                curveToRelative(1.47f, 0.46f, 2.7f, 1.4f, 3.68f, 2.57f)
                horizontalLineToRelative(-3.39f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(3.25f)
                close()
                moveTo(6f, 15f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(2f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _SkipForwardTab24!!
    }

@Suppress("ObjectPropertyName")
private var _SkipForwardTab24: ImageVector? = null
