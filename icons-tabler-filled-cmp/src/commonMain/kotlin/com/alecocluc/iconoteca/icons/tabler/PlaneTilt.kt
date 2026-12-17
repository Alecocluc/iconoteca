package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.PlaneTilt: ImageVector
    get() {
        if (_PlaneTilt != null) {
            return _PlaneTilt!!
        }
        _PlaneTilt = ImageVector.Builder(
            name = "PlaneTilt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.107f, 2.893f)
                arcToRelative(3.047f, 3.047f, 0f, false, true, 0.012f, 4.302f)
                lineToRelative(-2.479f, 2.564f)
                lineToRelative(2.309f, 6.925f)
                arcToRelative(1f, 1f, 0f, false, true, -0.235f, 1.016f)
                lineToRelative(-2.5f, 2.55f)
                arcToRelative(1f, 1f, 0f, false, true, -1.596f, -0.229f)
                lineToRelative(-2.864f, -5.36f)
                lineToRelative(-1.754f, 1.753f)
                verticalLineToRelative(2.586f)
                arcToRelative(1f, 1f, 0f, false, true, -0.293f, 0.707f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.656f, -0.39f)
                lineToRelative(-1.341f, -4.027f)
                lineToRelative(-4.025f, -1.342f)
                arcToRelative(1f, 1f, 0f, false, true, -0.391f, -1.656f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.706f, -0.292f)
                horizontalLineToRelative(2.586f)
                lineToRelative(1.757f, -1.757f)
                lineToRelative(-5.317f, -2.863f)
                arcToRelative(1f, 1f, 0f, false, true, -0.233f, -1.587f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.023f, -0.242f)
                lineToRelative(6.925f, 2.309f)
                lineToRelative(2.552f, -2.467f)
                arcToRelative(3.05f, 3.05f, 0f, false, true, 4.314f, 0f)
            }
        }.build()
        return _PlaneTilt!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneTilt: ImageVector? = null
