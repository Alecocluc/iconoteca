package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CodeFork: ImageVector
    get() {
        if (_CodeFork != null) {
            return _CodeFork!!
        }
        _CodeFork = ImageVector.Builder(
            name = "CodeFork",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 104f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(80f, -24f)
                curveToRelative(0f, 32.8f, -19.7f, 61f, -48f, 73.3f)
                lineToRelative(0f, 22.7f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(128f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -22.7f)
                curveToRelative(-28.3f, -12.3f, -48f, -40.5f, -48f, -73.3f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 32.8f, -19.7f, 61f, -48f, 73.3f)
                lineToRelative(0f, 22.7f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 70.7f)
                curveToRelative(28.3f, 12.3f, 48f, 40.5f, 48f, 73.3f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                reflectiveCurveToRelative(-80f, -35.8f, -80f, -80f)
                curveToRelative(0f, -32.8f, 19.7f, -61f, 48f, -73.3f)
                lineToRelative(0f, -70.7f)
                lineToRelative(-32f, 0f)
                curveTo(98.1f, 288f, 48f, 237.9f, 48f, 176f)
                lineToRelative(0f, -22.7f)
                curveTo(19.7f, 141f, 0f, 112.8f, 0f, 80f)
                curveTo(0f, 35.8f, 35.8f, 0f, 80f, 0f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                close()
                moveToRelative(208f, 24f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveTo(248f, 432f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _CodeFork!!
    }

@Suppress("ObjectPropertyName")
private var _CodeFork: ImageVector? = null
