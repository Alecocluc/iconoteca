package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RatingMature20: ImageVector
    get() {
        if (_RatingMature20 != null) {
            return _RatingMature20!!
        }
        _RatingMature20 = ImageVector.Builder(
            name = "RatingMature20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.92f, 7.24f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 7.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(9.24f)
                lineToRelative(1.58f, 2.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.84f, 0f)
                lineTo(12f, 9.24f)
                verticalLineToRelative(3.26f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, -0.26f)
                lineTo(10f, 10.56f)
                lineTo(7.92f, 7.24f)
                close()
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _RatingMature20!!
    }

@Suppress("ObjectPropertyName")
private var _RatingMature20: ImageVector? = null
