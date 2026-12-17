package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hackerrank: ImageVector
    get() {
        if (_Hackerrank != null) {
            return _Hackerrank!!
        }
        _Hackerrank = ImageVector.Builder(
            name = "Hackerrank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(9.95f, 8.002f)
                horizontalLineToRelative(1.805f)
                curveToRelative(0.061f, 0f, 0.111f, 0.05f, 0.111f, 0.111f)
                verticalLineToRelative(7.767f)
                curveToRelative(0f, 0.061f, -0.05f, 0.111f, -0.11f, 0.111f)
                horizontalLineTo(9.95f)
                curveToRelative(-0.061f, 0f, -0.111f, -0.05f, -0.111f, -0.11f)
                verticalLineToRelative(-2.87f)
                horizontalLineTo(7.894f)
                verticalLineToRelative(2.87f)
                curveToRelative(0f, 0.06f, -0.05f, 0.11f, -0.11f, 0.11f)
                horizontalLineTo(5.976f)
                arcToRelative(0.11f, 0.11f, 0f, false, true, -0.11f, -0.11f)
                verticalLineTo(8.112f)
                curveToRelative(0f, -0.06f, 0.05f, -0.11f, 0.11f, -0.11f)
                horizontalLineToRelative(1.806f)
                curveToRelative(0.061f, 0f, 0.11f, 0.05f, 0.11f, 0.11f)
                verticalLineToRelative(2.869f)
                horizontalLineTo(9.84f)
                verticalLineToRelative(-2.87f)
                curveToRelative(0f, -0.06f, 0.05f, -0.11f, 0.11f, -0.11f)
                close()
                moveToRelative(2.999f, 0f)
                horizontalLineToRelative(5.778f)
                curveToRelative(0.061f, 0f, 0.111f, 0.05f, 0.111f, 0.11f)
                verticalLineToRelative(7.767f)
                arcToRelative(0.11f, 0.11f, 0f, false, true, -0.11f, 0.112f)
                horizontalLineToRelative(-5.78f)
                arcToRelative(0.11f, 0.11f, 0f, false, true, -0.11f, -0.11f)
                verticalLineTo(8.111f)
                curveToRelative(0f, -0.06f, 0.05f, -0.11f, 0.11f, -0.11f)
                close()
            }
        }.build()
        return _Hackerrank!!
    }

@Suppress("ObjectPropertyName")
private var _Hackerrank: ImageVector? = null
