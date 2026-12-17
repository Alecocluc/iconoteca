package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArrowDown28: ImageVector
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
                moveTo(14f, 4.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.5f, 5.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.72f)
                horizontalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(4.57f)
                arcToRelative(7.57f, 7.57f, 0f, false, false, -0.05f, 1.5f)
                horizontalLineTo(7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.43f, -10.98f)
                arcToRelative(7f, 7f, 0f, false, true, 13.86f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.96f, 6.56f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, -1.44f, -1.71f)
                arcToRelative(4f, 4f, 0f, false, false, -3.95f, -3.37f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.72f)
                arcTo(5.5f, 5.5f, 0f, false, false, 14f, 4.5f)
                close()
                moveToRelative(12f, 15f)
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
