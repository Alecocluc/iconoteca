package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MugSaucer: ImageVector
    get() {
        if (_MugSaucer != null) {
            return _MugSaucer!!
        }
        _MugSaucer = ImageVector.Builder(
            name = "MugSaucer",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(352f, 0f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                reflectiveCurveTo(518.7f, 288f, 448f, 288f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineToRelative(-192f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(64f, 64f)
                close()
                moveToRelative(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(0f, 128f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                close()
                moveTo(64f, 448f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(64f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _MugSaucer!!
    }

@Suppress("ObjectPropertyName")
private var _MugSaucer: ImageVector? = null
