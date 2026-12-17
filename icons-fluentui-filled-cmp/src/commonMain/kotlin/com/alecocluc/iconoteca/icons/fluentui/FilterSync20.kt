package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FilterSync20: ImageVector
    get() {
        if (_FilterSync20 != null) {
            return _FilterSync20!!
        }
        _FilterSync20 = ImageVector.Builder(
            name = "FilterSync20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(-0.52f, -4.25f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, 3.27f, 0.73f)
                verticalLineTo(11f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.98f)
                close()
                moveTo(14.5f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.15f)
                arcToRelative(3f, 3f, 0f, false, false, 3.62f, -0.48f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.39f, 0.33f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(9.02f, 6f)
                curveToRelative(0.05f, 0.52f, 0.17f, 1.03f, 0.36f, 1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.27f)
                close()
                moveToRelative(7.48f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.15f)
                arcToRelative(3f, 3f, 0f, false, false, -3.62f, 0.48f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                arcTo(2f, 2f, 0f, false, true, 15.48f, 4f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _FilterSync20!!
    }

@Suppress("ObjectPropertyName")
private var _FilterSync20: ImageVector? = null
