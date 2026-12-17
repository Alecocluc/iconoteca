package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Myanimelist: ImageVector
    get() {
        if (_Myanimelist != null) {
            return _Myanimelist!!
        }
        _Myanimelist = ImageVector.Builder(
            name = "Myanimelist",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.921f, 6.479f)
                curveToRelative(-0.82f, 0f, -3.683f, 0f, -4.947f, 3.156f)
                curveToRelative(-0.662f, 1.652f, -0.986f, 4.812f, 0.876f, 7.886f)
                lineToRelative(1.934f, -1.41f)
                reflectiveCurveToRelative(-0.767f, -1.095f, -1.083f, -3.191f)
                horizontalLineToRelative(2.897f)
                lineToRelative(0.022f, 3.19f)
                horizontalLineToRelative(2.604f)
                verticalLineTo(8.835f)
                horizontalLineToRelative(-2.581f)
                verticalLineToRelative(2.043f)
                lineToRelative(-2.46f, -0.023f)
                reflectiveCurveToRelative(0.413f, -2.408f, 2.877f, -2.336f)
                horizontalLineToRelative(2.454f)
                lineToRelative(-0.572f, -2.04f)
                close()
                moveTo(0f, 6.528f)
                verticalLineToRelative(9.624f)
                horizontalLineToRelative(2.348f)
                verticalLineToRelative(-5.84f)
                lineToRelative(2.031f, 2.664f)
                lineToRelative(2.047f, -2.652f)
                verticalLineToRelative(5.828f)
                horizontalLineToRelative(2.336f)
                verticalLineTo(6.528f)
                horizontalLineTo(6.437f)
                lineTo(4.368f, 9.474f)
                lineTo(2.31f, 6.528f)
                close()
                moveToRelative(18.447f, 0.022f)
                verticalLineToRelative(9.583f)
                horizontalLineToRelative(5.022f)
                lineTo(24f, 14.09f)
                horizontalLineToRelative(-3.232f)
                verticalLineTo(6.55f)
                close()
            }
        }.build()
        return _Myanimelist!!
    }

@Suppress("ObjectPropertyName")
private var _Myanimelist: ImageVector? = null
