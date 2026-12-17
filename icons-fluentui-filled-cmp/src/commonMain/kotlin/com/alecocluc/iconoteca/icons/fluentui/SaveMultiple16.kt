package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SaveMultiple16: ImageVector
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
                moveTo(14f, 7.12f)
                verticalLineTo(10f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(6f)
                arcToRelative(2.04f, 2.04f, 0f, false, true, -1.73f, -1f)
                horizontalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5.3f)
                lineToRelative(0.41f, 0.41f)
                arcTo(1.96f, 1.96f, 0f, false, true, 14f, 7.12f)
                close()
                moveTo(8f, 2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(2f)
                close()
                moveTo(5f, 12f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineTo(5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5.12f)
                curveToRelative(0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f)
                lineTo(10.3f, 2.59f)
                arcTo(2f, 2f, 0f, false, false, 9f, 2f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _SaveMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _SaveMultiple16: ImageVector? = null
