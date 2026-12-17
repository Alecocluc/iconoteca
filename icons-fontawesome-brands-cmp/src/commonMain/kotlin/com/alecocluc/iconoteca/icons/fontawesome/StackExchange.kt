package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.StackExchange: ImageVector
    get() {
        if (_StackExchange != null) {
            return _StackExchange!!
        }
        _StackExchange = ImageVector.Builder(
            name = "StackExchange",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.1f, 332.3f)
                lineToRelative(412.7f, 0f)
                lineToRelative(0f, 22f)
                curveToRelative(0f, 37.7f, -29.3f, 68f, -65.3f, 68f)
                lineToRelative(-19f, 0f)
                lineToRelative(-86.8f, 89.7f)
                lineToRelative(0f, -89.7f)
                lineToRelative(-176.3f, 0f)
                curveToRelative(-36f, 0f, -65.3f, -30.3f, -65.3f, -68f)
                lineToRelative(0f, -22f)
                close()
                moveToRelative(0f, -23.6f)
                lineToRelative(412.7f, 0f)
                lineToRelative(0f, -85f)
                lineToRelative(-412.7f, 0f)
                lineToRelative(0f, 85f)
                close()
                moveToRelative(0f, -109.4f)
                lineToRelative(412.7f, 0f)
                lineToRelative(0f, -85f)
                lineToRelative(-412.7f, 0f)
                lineToRelative(0f, 85f)
                close()
                moveTo(365.4f, 0f)
                lineTo(83.4f, 0f)
                curveToRelative(-36f, 0f, -65.3f, 30.3f, -65.3f, 67.7f)
                lineToRelative(0f, 22.3f)
                lineToRelative(412.7f, 0f)
                lineToRelative(0f, -22.3f)
                curveTo(430.7f, 30.3f, 401.4f, 0f, 365.4f, 0f)
                close()
            }
        }.build()
        return _StackExchange!!
    }

@Suppress("ObjectPropertyName")
private var _StackExchange: ImageVector? = null
