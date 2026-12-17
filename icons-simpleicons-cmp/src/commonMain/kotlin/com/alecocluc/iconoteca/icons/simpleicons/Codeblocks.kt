package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codeblocks: ImageVector
    get() {
        if (_Codeblocks != null) {
            return _Codeblocks!!
        }
        _Codeblocks = ImageVector.Builder(
            name = "Codeblocks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.011f, 0f)
                verticalLineToRelative(8.406f)
                horizontalLineTo(8.61f)
                verticalLineTo(0f)
                close()
                moveToRelative(15.39f, 0f)
                verticalLineToRelative(8.406f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                close()
                moveTo(8.972f, 0.658f)
                lineToRelative(0.012f, 7.869f)
                lineToRelative(2.54f, 2.43f)
                lineToRelative(0.007f, -5.564f)
                close()
                moveToRelative(6.066f, 0f)
                lineToRelative(-2.555f, 4.735f)
                lineToRelative(0.004f, 5.564f)
                lineToRelative(2.54f, -2.43f)
                close()
                moveTo(0.332f, 8.768f)
                lineToRelative(5.52f, 2.677f)
                lineToRelative(5.655f, -0.006f)
                lineToRelative(-2.773f, -2.67f)
                close()
                moveToRelative(14.944f, 0f)
                lineTo(12.53f, 11.49f)
                lineToRelative(5.655f, -0.09f)
                lineToRelative(5.498f, -2.631f)
                close()
                moveToRelative(-9.323f, 3.855f)
                lineTo(0.318f, 15.232f)
                horizontalLineToRelative(8.405f)
                lineToRelative(2.748f, -2.722f)
                close()
                moveToRelative(6.565f, -0.113f)
                lineToRelative(2.747f, 2.722f)
                horizontalLineToRelative(8.402f)
                lineToRelative(-5.586f, -2.609f)
                close()
                moveToRelative(-1.006f, 0.533f)
                lineToRelative(-2.54f, 2.43f)
                lineToRelative(-0.011f, 7.873f)
                lineToRelative(2.555f, -4.74f)
                close()
                moveToRelative(0.964f, 0f)
                lineToRelative(-0.008f, 5.564f)
                lineToRelative(2.559f, 4.74f)
                lineToRelative(-0.011f, -7.874f)
                close()
                moveTo(0f, 15.598f)
                verticalLineTo(24f)
                horizontalLineToRelative(8.598f)
                verticalLineToRelative(-8.402f)
                close()
                moveToRelative(15.39f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(8.598f)
                verticalLineToRelative(-8.402f)
                close()
            }
        }.build()
        return _Codeblocks!!
    }

@Suppress("ObjectPropertyName")
private var _Codeblocks: ImageVector? = null
