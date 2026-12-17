package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Copy: ImageVector
    get() {
        if (_Copy != null) {
            return _Copy!!
        }
        _Copy = ImageVector.Builder(
            name = "Copy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.926f, 7.074f)
                arcToRelative(3.67f, 3.67f, 0f, false, true, 1.074f, 2.593f)
                verticalLineToRelative(8.666f)
                arcToRelative(3.667f, 3.667f, 0f, false, true, -3.667f, 3.667f)
                horizontalLineToRelative(-8.666f)
                arcToRelative(3.667f, 3.667f, 0f, false, true, -3.667f, -3.667f)
                verticalLineToRelative(-8.666f)
                quadToRelative(0f, -0.053f, 0.005f, -0.102f)
                arcToRelative(3.66f, 3.66f, 0f, false, true, 3.662f, -3.565f)
                horizontalLineToRelative(8.666f)
                curveToRelative(0.973f, 0f, 1.905f, 0.386f, 2.593f, 1.074f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.374f, 3.514f)
                arcToRelative(1f, 1f, 0f, true, true, -1.748f, 0.972f)
                curveToRelative(-0.221f, -0.398f, -0.342f, -0.486f, -0.626f, -0.486f)
                horizontalLineToRelative(-10f)
                curveToRelative(-0.548f, 0f, -1f, 0.452f, -1f, 1f)
                verticalLineToRelative(9.998f)
                curveToRelative(0f, 0.36f, 0.194f, 0.692f, 0.507f, 0.87f)
                arcToRelative(1f, 1f, 0f, true, true, -0.99f, 1.738f)
                arcToRelative(3f, 3f, 0f, false, true, -1.517f, -2.606f)
                verticalLineToRelative(-10f)
                curveToRelative(0f, -1.652f, 1.348f, -3f, 3f, -3f)
                horizontalLineToRelative(10f)
                curveToRelative(1.094f, 0f, 1.828f, 0.533f, 2.374f, 1.514f)
            }
        }.build()
        return _Copy!!
    }

@Suppress("ObjectPropertyName")
private var _Copy: ImageVector? = null
