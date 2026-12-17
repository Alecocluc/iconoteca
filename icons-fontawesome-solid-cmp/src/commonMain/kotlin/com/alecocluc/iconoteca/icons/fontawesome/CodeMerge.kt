package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CodeMerge: ImageVector
    get() {
        if (_CodeMerge != null) {
            return _CodeMerge!!
        }
        _CodeMerge = ImageVector.Builder(
            name = "CodeMerge",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveToRelative(32.4f, 97.2f)
                curveToRelative(28f, -12.4f, 47.6f, -40.5f, 47.6f, -73.2f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveTo(0f, 35.8f, 0f, 80f)
                curveToRelative(0f, 32.8f, 19.7f, 61f, 48f, 73.3f)
                lineToRelative(0f, 205.3f)
                curveTo(19.7f, 371f, 0f, 399.2f, 0f, 432f)
                curveTo(0f, 476.2f, 35.8f, 512f, 80f, 512f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -32.8f, -19.7f, -61f, -48f, -73.3f)
                lineToRelative(0f, -86.6f)
                curveToRelative(26.7f, 20.1f, 60f, 32f, 96f, 32f)
                lineToRelative(86.7f, 0f)
                curveToRelative(12.3f, 28.3f, 40.5f, 48f, 73.3f, 48f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                reflectiveCurveToRelative(-35.8f, -80f, -80f, -80f)
                curveToRelative(-32.8f, 0f, -61f, 19.7f, -73.3f, 48f)
                lineTo(208f, 240f)
                curveToRelative(-49.9f, 0f, -91f, -38.1f, -95.6f, -86.8f)
                close()
                moveTo(80f, 408f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveTo(344f, 272f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
            }
        }.build()
        return _CodeMerge!!
    }

@Suppress("ObjectPropertyName")
private var _CodeMerge: ImageVector? = null
