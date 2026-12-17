package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudArrowDown28: ImageVector
    get() {
        if (_CloudArrowDown28 != null) {
            return _CloudArrowDown28!!
        }
        _CloudArrowDown28 = ImageVector.Builder(
            name = "CloudArrowDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 20f)
                horizontalLineToRelative(4.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 13.88f, -4.42f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, -4.97f, -6.56f)
                arcTo(7f, 7f, 0f, false, false, 14f, 3f)
                close()
                moveToRelative(12f, 16.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(20f, 22.29f)
                verticalLineTo(15.5f)
                close()
            }
        }.build()
        return _CloudArrowDown28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown28: ImageVector? = null
