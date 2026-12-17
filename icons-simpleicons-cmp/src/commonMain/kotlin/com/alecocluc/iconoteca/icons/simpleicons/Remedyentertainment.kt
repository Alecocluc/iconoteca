package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Remedyentertainment: ImageVector
    get() {
        if (_Remedyentertainment != null) {
            return _Remedyentertainment!!
        }
        _Remedyentertainment = ImageVector.Builder(
            name = "Remedyentertainment",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.717f, 5.245f)
                verticalLineToRelative(6.613f)
                arcToRelative(3.309f, 3.309f, 0f, false, false, 3.306f, -3.307f)
                arcToRelative(3.31f, 3.31f, 0f, false, false, -3.306f, -3.306f)
                close()
                moveToRelative(-4.594f, 0f)
                horizontalLineToRelative(-3.45f)
                verticalLineToRelative(6.613f)
                horizontalLineToRelative(3.455f)
                arcToRelative(3.309f, 3.309f, 0f, false, false, 3.306f, -3.307f)
                arcToRelative(3.312f, 3.312f, 0f, false, false, -3.311f, -3.306f)
                close()
                moveToRelative(11.448f, 9.915f)
                verticalLineToRelative(-1.507f)
                arcToRelative(8.578f, 8.578f, 0f, false, true, -2.714f, 2.379f)
                lineToRelative(2.714f, 4.792f)
                verticalLineToRelative(-2.878f)
                lineTo(24f, 24f)
                horizontalLineToRelative(-7.574f)
                lineToRelative(-2.709f, -4.789f)
                verticalLineTo(24f)
                horizontalLineToRelative(-1.656f)
                lineToRelative(-3.907f, -6.897f)
                horizontalLineTo(5.673f)
                verticalLineTo(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                horizontalLineToRelative(9.123f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 4.589f, 1.337f)
                verticalLineTo(0f)
                arcToRelative(8.551f, 8.551f, 0f, false, true, 6.859f, 3.441f)
                verticalLineTo(1.939f)
                arcToRelative(8.527f, 8.527f, 0f, false, true, 3.133f, 6.612f)
                arcToRelative(8.516f, 8.516f, 0f, false, true, -3.133f, 6.609f)
                close()
            }
        }.build()
        return _Remedyentertainment!!
    }

@Suppress("ObjectPropertyName")
private var _Remedyentertainment: ImageVector? = null
