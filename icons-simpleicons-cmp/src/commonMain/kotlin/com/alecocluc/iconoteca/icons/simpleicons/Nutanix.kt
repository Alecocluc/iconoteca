package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nutanix: ImageVector
    get() {
        if (_Nutanix != null) {
            return _Nutanix!!
        }
        _Nutanix = ImageVector.Builder(
            name = "Nutanix",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.394f, 3.617f)
                arcToRelative(0.395f, 0.395f, 0f, false, false, -0.393f, 0.395f)
                curveToRelative(0f, 0.12f, 0.054f, 0.225f, 0.14f, 0.297f)
                lineToRelative(8.506f, 7.404f)
                arcToRelative(0.39f, 0.39f, 0f, false, true, -0.013f, 0.588f)
                lineToRelative(-8.52f, 7.412f)
                arcToRelative(0.393f, 0.393f, 0f, false, false, 0.28f, 0.67f)
                horizontalLineToRelative(4.86f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, 0.265f, -0.104f)
                lineToRelative(9.17f, -7.98f)
                arcToRelative(0.396f, 0.396f, 0f, false, false, 0f, -0.596f)
                lineTo(5.52f, 3.721f)
                arcToRelative(0.386f, 0.386f, 0f, false, false, -0.264f, -0.104f)
                close()
                moveToRelative(18.358f, 0f)
                arcToRelative(0.389f, 0.389f, 0f, false, false, -0.273f, 0.113f)
                lineToRelative(-4.716f, 4.106f)
                arcToRelative(0.392f, 0.392f, 0f, false, false, -0.04f, 0.564f)
                lineToRelative(2.427f, 2.114f)
                arcToRelative(0.393f, 0.393f, 0f, false, false, 0.291f, 0.13f)
                arcToRelative(0.394f, 0.394f, 0f, false, false, 0.278f, -0.119f)
                lineToRelative(7.127f, -6.203f)
                arcToRelative(0.389f, 0.389f, 0f, false, false, 0.154f, -0.31f)
                arcToRelative(0.395f, 0.395f, 0f, false, false, -0.393f, -0.395f)
                close()
                moveToRelative(-2.31f, 9.742f)
                curveToRelative(-0.116f, 0f, -0.22f, 0.05f, -0.292f, 0.13f)
                lineToRelative(-2.426f, 2.113f)
                arcToRelative(0.392f, 0.392f, 0f, false, false, 0.039f, 0.564f)
                lineToRelative(4.716f, 4.104f)
                curveToRelative(0.07f, 0.07f, 0.166f, 0.113f, 0.273f, 0.113f)
                horizontalLineToRelative(4.855f)
                arcToRelative(0.393f, 0.393f, 0f, false, false, 0.239f, -0.705f)
                lineToRelative(-7.127f, -6.203f)
                arcToRelative(0.393f, 0.393f, 0f, false, false, -0.278f, -0.116f)
                close()
            }
        }.build()
        return _Nutanix!!
    }

@Suppress("ObjectPropertyName")
private var _Nutanix: ImageVector? = null
