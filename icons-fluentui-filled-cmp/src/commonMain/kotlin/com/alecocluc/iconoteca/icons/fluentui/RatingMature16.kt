package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RatingMature16: ImageVector
    get() {
        if (_RatingMature16 != null) {
            return _RatingMature16!!
        }
        _RatingMature16 = ImageVector.Builder(
            name = "RatingMature16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(3.92f, 0.74f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(7.24f)
                lineToRelative(1.58f, 2.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.84f, 0f)
                lineTo(10f, 7.24f)
                verticalLineToRelative(3.26f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, -0.26f)
                lineTo(8f, 8.56f)
                lineTo(5.92f, 5.24f)
                close()
            }
        }.build()
        return _RatingMature16!!
    }

@Suppress("ObjectPropertyName")
private var _RatingMature16: ImageVector? = null
