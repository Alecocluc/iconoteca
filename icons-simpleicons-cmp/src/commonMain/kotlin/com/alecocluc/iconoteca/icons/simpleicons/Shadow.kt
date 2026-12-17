package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Shadow: ImageVector
    get() {
        if (_Shadow != null) {
            return _Shadow!!
        }
        _Shadow = ImageVector.Builder(
            name = "Shadow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.3727f, 0f, 0f, 5.3727f, 0f, 12f)
                curveToRelative(0f, 3.5145f, 1.511f, 6.6754f, 3.9181f, 8.8702f)
                arcToRelative(4.457f, 4.457f, 0f, false, true, -0.1998f, -1.3238f)
                curveToRelative(0f, -2.4597f, 1.9938f, -4.4535f, 4.4536f, -4.4535f)
                curveToRelative(2.4596f, 0f, 4.4535f, 1.9938f, 4.4535f, 4.4535f)
                curveToRelative(0f, 1.9565f, -1.262f, 3.6171f, -3.016f, 4.2153f)
                curveTo(10.382f, 23.9178f, 11.1815f, 24f, 12f, 24f)
                curveToRelative(6.6273f, 0f, 12f, -5.3727f, 12f, -12f)
                reflectiveCurveTo(18.6273f, 0f, 12f, 0f)
                close()
            }
        }.build()
        return _Shadow!!
    }

@Suppress("ObjectPropertyName")
private var _Shadow: ImageVector? = null
