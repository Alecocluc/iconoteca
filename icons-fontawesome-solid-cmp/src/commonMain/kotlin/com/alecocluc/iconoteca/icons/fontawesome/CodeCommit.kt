package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CodeCommit: ImageVector
    get() {
        if (_CodeCommit != null) {
            return _CodeCommit!!
        }
        _CodeCommit = ImageVector.Builder(
            name = "CodeCommit",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 336f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, false, 0f, 160f)
                close()
                moveToRelative(156.8f, -48f)
                curveTo(430f, 361f, 365.4f, 416f, 288f, 416f)
                reflectiveCurveTo(146f, 361f, 131.2f, 288f)
                lineTo(32f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(99.2f, 0f)
                curveTo(146f, 151f, 210.6f, 96f, 288f, 96f)
                reflectiveCurveToRelative(142f, 55f, 156.8f, 128f)
                lineToRelative(99.2f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-99.2f, 0f)
                close()
            }
        }.build()
        return _CodeCommit!!
    }

@Suppress("ObjectPropertyName")
private var _CodeCommit: ImageVector? = null
