package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CodeBranch: ImageVector
    get() {
        if (_CodeBranch != null) {
            return _CodeBranch!!
        }
        _CodeBranch = ImageVector.Builder(
            name = "CodeBranch",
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
                lineToRelative(0f, 70.7f)
                lineToRelative(176f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -22.7f)
                curveToRelative(-28.3f, -12.3f, -48f, -40.5f, -48f, -73.3f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 32.8f, -19.7f, 61f, -48f, 73.3f)
                lineToRelative(0f, 22.7f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                lineToRelative(-176f, 0f)
                lineToRelative(0f, 70.7f)
                curveToRelative(28.3f, 12.3f, 48f, 40.5f, 48f, 73.3f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                reflectiveCurveTo(0f, 476.2f, 0f, 432f)
                curveToRelative(0f, -32.8f, 19.7f, -61f, 48f, -73.3f)
                lineToRelative(0f, -205.3f)
                curveTo(19.7f, 141f, 0f, 112.8f, 0f, 80f)
                curveTo(0f, 35.8f, 35.8f, 0f, 80f, 0f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                close()
                moveToRelative(232f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveTo(80f, 456f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _CodeBranch!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBranch: ImageVector? = null
