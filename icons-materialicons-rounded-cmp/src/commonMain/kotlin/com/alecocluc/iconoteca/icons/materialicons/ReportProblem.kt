package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ReportProblem: ImageVector
    get() {
        if (_ReportProblem != null) {
            return _ReportProblem!!
        }
        _ReportProblem = ImageVector.Builder(
            name = "ReportProblem",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.73f, 21f)
                horizontalLineToRelative(18.53f)
                curveToRelative(0.77f, 0f, 1.25f, -0.83f, 0.87f, -1.5f)
                lineToRelative(-9.27f, -16f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.73f, 0f)
                lineToRelative(-9.27f, 16f)
                curveToRelative(-0.38f, 0.67f, 0.1f, 1.5f, 0.87f, 1.5f)
                close()
                moveTo(13f, 18f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-1f, -4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _ReportProblem!!
    }

@Suppress("ObjectPropertyName")
private var _ReportProblem: ImageVector? = null
