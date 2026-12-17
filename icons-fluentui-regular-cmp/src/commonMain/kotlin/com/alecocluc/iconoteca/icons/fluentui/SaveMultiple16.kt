package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SaveMultiple16: ImageVector
    get() {
        if (_SaveMultiple16 != null) {
            return _SaveMultiple16!!
        }
        _SaveMultiple16 = ImageVector.Builder(
            name = "SaveMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.3f, 2.59f)
                lineTo(11.4f, 3.7f)
                curveToRelative(0.38f, 0.37f, 0.59f, 0.88f, 0.59f, 1.41f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(4.88f)
                curveToRelative(0.53f, 0f, 1.04f, 0.21f, 1.41f, 0.59f)
                close()
                moveTo(8f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                close()
                moveToRelative(-3f, 8f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5.7f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.3f, -0.7f)
                verticalLineTo(5.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, -0.7f)
                lineTo(9.6f, 3.28f)
                arcTo(1f, 1f, 0f, false, false, 9f, 3.02f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, -0.3f)
                close()
                moveTo(14f, 10f)
                verticalLineTo(7.12f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -0.59f, -1.41f)
                lineTo(13f, 5.3f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(4.27f)
                arcTo(2.04f, 2.04f, 0f, false, false, 6f, 14f)
                horizontalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _SaveMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _SaveMultiple16: ImageVector? = null
