package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FilterSync24: ImageVector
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
                moveTo(8f, 13f)
                horizontalLineToRelative(6.03f)
                curveToRelative(-0.8f, -0.51f, -1.5f, -1.2f, -2f, -2f)
                horizontalLineTo(7.87f)
                arcTo(1f, 1f, 0f, false, false, 8f, 13f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(6.17f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -0.15f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(4.88f, 10f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                close()
            }
        }.build()
        return _FilterSync24!!
    }

@Suppress("ObjectPropertyName")
private var _FilterSync24: ImageVector? = null
