package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckboxCheckedSync16: ImageVector
    get() {
        if (_CheckboxCheckedSync16 != null) {
            return _CheckboxCheckedSync16!!
        }
        _CheckboxCheckedSync16 = ImageVector.Builder(
            name = "CheckboxCheckedSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 0f, 2.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2.5f, 12f)
                horizontalLineToRelative(3.52f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0f, -1f)
                horizontalLineTo(2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 9.5f)
                verticalLineToRelative(-7f)
                curveTo(1f, 1.67f, 1.67f, 1f, 2.5f, 1f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.52f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 1f, 0f)
                verticalLineTo(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 0f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(6.35f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(5f, 7.29f)
                lineTo(3.85f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveTo(7f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -1.72f, -0.1f)
                arcToRelative(2f, 2f, 0f, false, false, -0.66f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcTo(3f, 3f, 0f, false, true, 13f, 9.15f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.88f, 5.53f)
                arcToRelative(3f, 3f, 0f, false, true, -2.62f, -0.18f)
                verticalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, 0.94f, 0.25f)
                arcToRelative(2f, 2f, 0f, false, false, 1.44f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.66f)
                close()
            }
        }.build()
        return _CheckboxCheckedSync16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckboxCheckedSync16: ImageVector? = null
