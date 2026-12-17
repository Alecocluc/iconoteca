package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentArrowUp24: ImageVector
    get() {
        if (_DocumentArrowUp24 != null) {
            return _DocumentArrowUp24!!
        }
        _DocumentArrowUp24 = ImageVector.Builder(
            name = "DocumentArrowUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(5.67f, -10f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, 0.59f)
                lineTo(19.4f, 8.4f)
                arcTo(2f, 2f, 0f, false, true, 20f, 9.83f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-6.81f)
                curveToRelative(0.43f, -0.44f, 0.79f, -0.95f, 1.08f, -1.5f)
                horizontalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(10f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7.08f)
                curveToRelative(-0.52f, 0.08f, -1.03f, 0.22f, -1.5f, 0.42f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.17f)
                close()
                moveTo(6.85f, 14.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(6f, 15.71f)
                verticalLineToRelative(4.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4.8f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveTo(13.5f, 8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.38f)
                lineTo(13.5f, 4.62f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _DocumentArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentArrowUp24: ImageVector? = null
