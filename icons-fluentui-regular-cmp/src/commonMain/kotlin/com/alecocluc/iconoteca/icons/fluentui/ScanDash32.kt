package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScanDash32: ImageVector
    get() {
        if (_ScanDash32 != null) {
            return _ScanDash32!!
        }
        _ScanDash32 = ImageVector.Builder(
            name = "ScanDash32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 6.5f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(0f, 24f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 25.5f)
                verticalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 30f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6.5f)
                close()
                moveTo(28f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 6.5f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.5f)
                close()
                moveTo(25.5f, 28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(8f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _ScanDash32!!
    }

@Suppress("ObjectPropertyName")
private var _ScanDash32: ImageVector? = null
