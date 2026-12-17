package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceDizzy: ImageVector
    get() {
        if (_FaceDizzy != null) {
            return _FaceDizzy!!
        }
        _FaceDizzy = ImageVector.Builder(
            name = "FaceDizzy",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, false, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, false, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveTo(134.1f, 153.9f)
                lineToRelative(25.9f, 25.9f)
                lineToRelative(25.9f, -25.9f)
                curveToRelative(7.8f, -7.8f, 20.5f, -7.8f, 28.3f, 0f)
                reflectiveCurveToRelative(7.8f, 20.5f, 0f, 28.3f)
                lineToRelative(-25.9f, 25.9f)
                lineToRelative(25.9f, 25.9f)
                curveToRelative(7.8f, 7.8f, 7.8f, 20.5f, 0f, 28.3f)
                reflectiveCurveToRelative(-20.5f, 7.8f, -28.3f, 0f)
                lineToRelative(-25.9f, -25.9f)
                lineToRelative(-25.9f, 25.9f)
                curveToRelative(-7.8f, 7.8f, -20.5f, 7.8f, -28.3f, 0f)
                reflectiveCurveToRelative(-7.8f, -20.5f, 0f, -28.3f)
                lineToRelative(25.9f, -25.9f)
                lineToRelative(-25.9f, -25.9f)
                curveToRelative(-7.8f, -7.8f, -7.8f, -20.5f, 0f, -28.3f)
                reflectiveCurveToRelative(20.5f, -7.8f, 28.3f, 0f)
                close()
                moveToRelative(192f, 0f)
                lineToRelative(25.9f, 25.9f)
                lineToRelative(25.9f, -25.9f)
                curveToRelative(7.8f, -7.8f, 20.5f, -7.8f, 28.3f, 0f)
                reflectiveCurveToRelative(7.8f, 20.5f, 0f, 28.3f)
                lineToRelative(-25.9f, 25.9f)
                lineToRelative(25.9f, 25.9f)
                curveToRelative(7.8f, 7.8f, 7.8f, 20.5f, 0f, 28.3f)
                reflectiveCurveToRelative(-20.5f, 7.8f, -28.3f, 0f)
                lineToRelative(-25.9f, -25.9f)
                lineToRelative(-25.9f, 25.9f)
                curveToRelative(-7.8f, 7.8f, -20.5f, 7.8f, -28.3f, 0f)
                reflectiveCurveToRelative(-7.8f, -20.5f, 0f, -28.3f)
                lineToRelative(25.9f, -25.9f)
                lineToRelative(-25.9f, -25.9f)
                curveToRelative(-7.8f, -7.8f, -7.8f, -20.5f, 0f, -28.3f)
                reflectiveCurveToRelative(20.5f, -7.8f, 28.3f, 0f)
                close()
                moveTo(256f, 288f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
            }
        }.build()
        return _FaceDizzy!!
    }

@Suppress("ObjectPropertyName")
private var _FaceDizzy: ImageVector? = null
