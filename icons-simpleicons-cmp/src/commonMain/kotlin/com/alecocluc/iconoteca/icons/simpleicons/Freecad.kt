package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Freecad: ImageVector
    get() {
        if (_Freecad != null) {
            return _Freecad!!
        }
        _Freecad = ImageVector.Builder(
            name = "Freecad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 0f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(7.996f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.288f, 0.566f)
                lineToRelative(-2.173f, 1.58f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.289f, 0.565f)
                verticalLineToRelative(0.586f)
                curveToRelative(0f, 0.224f, 0.107f, 0.434f, 0.289f, 0.566f)
                lineToRelative(1.895f, 1.377f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.254f, 0.783f)
                lineToRelative(-0.649f, 1.997f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.665f, 0.484f)
                horizontalLineTo(18.03f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.566f, 0.288f)
                lineToRelative(-0.344f, 0.474f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.1f, 0.627f)
                lineToRelative(0.724f, 2.229f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.254f, 0.782f)
                lineToRelative(-1.699f, 1.234f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.823f, 0f)
                lineToRelative(-1.895f, -1.377f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.628f, -0.099f)
                lineToRelative(-0.556f, 0.18f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.45f, 0.45f)
                lineToRelative(-0.724f, 2.228f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.665f, 0.484f)
                horizontalLineTo(2f)
                verticalLineTo(4f)
                close()
                moveToRelative(12f, 8f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _Freecad!!
    }

@Suppress("ObjectPropertyName")
private var _Freecad: ImageVector? = null
