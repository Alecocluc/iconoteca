package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Delete12: ImageVector
    get() {
        if (_Delete12 != null) {
            return _Delete12!!
        }
        _Delete12 = ImageVector.Builder(
            name = "Delete12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveTo(4f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.44f)
                lineToRelative(-0.44f, 5.17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 1.83f)
                horizontalLineTo(4.38f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -1.83f)
                lineTo(1.94f, 4f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(3.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                close()
                moveTo(5f, 5.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(3.38f, 9.09f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0.91f)
                horizontalLineToRelative(3.24f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.91f)
                lineTo(9.06f, 4f)
                horizontalLineTo(2.94f)
                lineToRelative(0.44f, 5.09f)
                close()
            }
        }.build()
        return _Delete12!!
    }

@Suppress("ObjectPropertyName")
private var _Delete12: ImageVector? = null
