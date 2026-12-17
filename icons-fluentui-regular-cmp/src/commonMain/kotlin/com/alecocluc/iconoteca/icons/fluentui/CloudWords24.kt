package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudWords24: ImageVector
    get() {
        if (_CloudWords24 != null) {
            return _CloudWords24!!
        }
        _CloudWords24 = ImageVector.Builder(
            name = "CloudWords24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 10.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                curveToRelative(0.01f, 0.4f, 0.34f, 0.71f, 0.74f, 0.71f)
                horizontalLineToRelative(0.26f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                horizontalLineToRelative(-11f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(0.26f)
                curveToRelative(0.4f, 0f, 0.73f, -0.31f, 0.75f, -0.71f)
                close()
                moveTo(12f, 5f)
                arcToRelative(6f, 6f, 0f, false, false, -5.92f, 5.02f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 19f)
                horizontalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0.42f, -8.98f)
                arcTo(6f, 6f, 0f, false, false, 12f, 5f)
                close()
                moveToRelative(-2f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-4.5f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(8.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _CloudWords24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords24: ImageVector? = null
