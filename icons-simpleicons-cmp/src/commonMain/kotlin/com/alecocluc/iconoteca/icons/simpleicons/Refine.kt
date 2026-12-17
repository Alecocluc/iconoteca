package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Refine: ImageVector
    get() {
        if (_Refine != null) {
            return _Refine!!
        }
        _Refine = ImageVector.Builder(
            name = "Refine",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.789f, 0.422f)
                arcToRelative(4.001f, 4.001f, 0f, false, false, -3.578f, 0f)
                lineToRelative(-8f, 4f)
                arcTo(4.0011f, 4.0011f, 0f, false, false, 0f, 8f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.515f, 0.856f, 2.9f, 2.211f, 3.578f)
                lineToRelative(8f, 4f)
                arcToRelative(4.001f, 4.001f, 0f, false, false, 3.578f, 0f)
                lineToRelative(8f, -4f)
                arcTo(4.0011f, 4.0011f, 0f, false, false, 24f, 16f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.515f, -0.856f, -2.9f, -2.211f, -3.578f)
                lineToRelative(-8f, -4f)
                close()
                moveTo(8f, 8f)
                curveToRelative(0f, -2.209f, 1.791f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.791f, 4f, 4f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 2.209f, -1.791f, 4f, -4f, 4f)
                reflectiveCurveToRelative(-4f, -1.791f, -4f, -4f)
                verticalLineTo(8f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0f, 1.105f, -0.895f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.895f, -2f, -2f)
                reflectiveCurveToRelative(0.895f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.895f, 2f, 2f)
                close()
            }
        }.build()
        return _Refine!!
    }

@Suppress("ObjectPropertyName")
private var _Refine: ImageVector? = null
