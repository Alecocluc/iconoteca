package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareCloseTray24: ImageVector
    get() {
        if (_ShareCloseTray24 != null) {
            return _ShareCloseTray24!!
        }
        _ShareCloseTray24 = ImageVector.Builder(
            name = "ShareCloseTray24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 17.75f)
                curveTo(2f, 18.99f, 3f, 20f, 4.25f, 20f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(22f, 5.01f, 21f, 4f, 19.75f, 4f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 4f, 2f, 5f, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                close()
                moveToRelative(2.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(4.25f)
                close()
                moveTo(12f, 16.75f)
                curveToRelative(0.2f, 0f, 0.39f, -0.07f, 0.53f, -0.22f)
                lineToRelative(3.25f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.97f, 1.97f)
                verticalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.44f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.14f, 0.15f, 0.33f, 0.22f, 0.53f, 0.22f)
                close()
            }
        }.build()
        return _ShareCloseTray24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareCloseTray24: ImageVector? = null
