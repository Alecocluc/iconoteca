package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FilterSync24: ImageVector
    get() {
        if (_FilterSync24 != null) {
            return _FilterSync24!!
        }
        _FilterSync24 = ImageVector.Builder(
            name = "FilterSync24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -11f, 0f)
                close()
                moveTo(20.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.03f, 0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.59f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.33f, -0.4f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(15f, 9.95f)
                verticalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.91f, 0.11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.77f, 0.65f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.18f, 0.19f)
                close()
                moveTo(7.5f, 12.5f)
                horizontalLineToRelative(5.85f)
                arcToRelative(6.54f, 6.54f, 0f, false, true, -1.33f, -1.5f)
                horizontalLineTo(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(3.5f, -5f)
                curveToRelative(0f, -0.52f, 0.06f, -1.02f, 0.17f, -1.5f)
                horizontalLineTo(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(11f)
                close()
                moveToRelative(2.5f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _FilterSync24!!
    }

@Suppress("ObjectPropertyName")
private var _FilterSync24: ImageVector? = null
