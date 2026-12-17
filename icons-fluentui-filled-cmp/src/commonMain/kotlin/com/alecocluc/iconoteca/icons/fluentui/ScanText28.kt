package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScanText28: ImageVector
    get() {
        if (_ScanText28 != null) {
            return _ScanText28!!
        }
        _ScanText28 = ImageVector.Builder(
            name = "ScanText28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4f)
                curveTo(4.78f, 4f, 4f, 4.78f, 4f, 5.75f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(0f, 20f)
                curveTo(4.78f, 24f, 4f, 23.22f, 4f, 22.25f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 26f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5.75f)
                close()
                moveTo(24f, 5.75f)
                curveTo(24f, 4.78f, 23.22f, 4f, 22.25f, 4f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 5.75f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.75f)
                close()
                moveTo(22.25f, 24f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 26f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.25f)
                close()
                moveTo(8f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _ScanText28!!
    }

@Suppress("ObjectPropertyName")
private var _ScanText28: ImageVector? = null
