package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googletv: ImageVector
    get() {
        if (_Googletv != null) {
            return _Googletv!!
        }
        _Googletv = ImageVector.Builder(
            name = "Googletv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.11f, 3.245f)
                arcTo(3.117f, 3.117f, 0f, false, false, 0f, 6.355f)
                verticalLineTo(13.7f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, 1.878f, 1.878f)
                horizontalLineToRelative(2.588f)
                verticalLineTo(5.124f)
                curveToRelative(0f, -0.73f, 0.313f, -1.399f, 0.814f, -1.879f)
                close()
                moveToRelative(3.944f, 0f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -1.879f, 1.879f)
                verticalLineTo(7.71f)
                horizontalLineToRelative(16.947f)
                verticalLineToRelative(0.021f)
                curveToRelative(0.73f, 0f, 1.398f, 0.313f, 1.878f, 0.814f)
                verticalLineToRelative(-2.19f)
                arcToRelative(3.117f, 3.117f, 0f, false, false, -3.11f, -3.11f)
                close()
                moveToRelative(12.48f, 5.176f)
                verticalLineToRelative(10.455f)
                curveToRelative(0f, 0.73f, -0.313f, 1.399f, -0.814f, 1.879f)
                horizontalLineToRelative(2.17f)
                arcToRelative(3.117f, 3.117f, 0f, false, false, 3.11f, -3.11f)
                verticalLineTo(10.3f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -1.878f, -1.878f)
                close()
                moveTo(0f, 15.475f)
                verticalLineToRelative(2.17f)
                arcToRelative(3.117f, 3.117f, 0f, false, false, 3.11f, 3.11f)
                horizontalLineToRelative(13.836f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, 1.878f, -1.879f)
                verticalLineTo(16.29f)
                horizontalLineTo(1.878f)
                curveToRelative(-0.73f, 0f, -1.398f, -0.314f, -1.878f, -0.814f)
            }
        }.build()
        return _Googletv!!
    }

@Suppress("ObjectPropertyName")
private var _Googletv: ImageVector? = null
