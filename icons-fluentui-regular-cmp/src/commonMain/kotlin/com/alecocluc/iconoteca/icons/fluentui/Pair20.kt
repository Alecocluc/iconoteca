package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pair20: ImageVector
    get() {
        if (_Pair20 != null) {
            return _Pair20!!
        }
        _Pair20 = ImageVector.Builder(
            name = "Pair20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.5f)
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                verticalLineToRelative(6.18f)
                arcTo(1.5f, 1.5f, 0f, true, false, 4.91f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.09f)
                arcTo(1.5f, 1.5f, 0f, true, false, 8.91f, 17f)
                horizontalLineToRelative(6.18f)
                arcTo(1.5f, 1.5f, 0f, true, false, 17f, 15.09f)
                verticalLineTo(8.9f)
                arcTo(1.5f, 1.5f, 0f, true, false, 15.09f, 7f)
                horizontalLineTo(13f)
                verticalLineTo(4.91f)
                arcTo(1.5f, 1.5f, 0f, true, false, 11.09f, 3f)
                horizontalLineTo(4.9f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 3.5f)
                close()
                moveTo(8.91f, 16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, -0.91f)
                verticalLineTo(13f)
                horizontalLineToRelative(3.09f)
                arcTo(1.5f, 1.5f, 0f, true, false, 13f, 11.09f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.09f)
                curveToRelative(0.15f, 0.43f, 0.48f, 0.76f, 0.91f, 0.91f)
                verticalLineToRelative(6.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, 0.91f)
                horizontalLineTo(8.9f)
                close()
                moveTo(4f, 11.09f)
                verticalLineTo(4.9f)
                curveToRelative(0.43f, -0.15f, 0.76f, -0.48f, 0.91f, -0.91f)
                horizontalLineToRelative(6.18f)
                curveToRelative(0.15f, 0.43f, 0.48f, 0.76f, 0.91f, 0.91f)
                verticalLineTo(7f)
                horizontalLineTo(8.91f)
                arcTo(1.5f, 1.5f, 0f, true, false, 7f, 8.91f)
                verticalLineTo(12f)
                horizontalLineTo(4.91f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, -0.91f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, 0.91f)
                horizontalLineTo(8f)
                verticalLineTo(8.91f)
                curveToRelative(0.43f, -0.15f, 0.76f, -0.48f, 0.91f, -0.91f)
                horizontalLineTo(12f)
                verticalLineToRelative(3.09f)
                close()
            }
        }.build()
        return _Pair20!!
    }

@Suppress("ObjectPropertyName")
private var _Pair20: ImageVector? = null
