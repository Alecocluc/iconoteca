package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CropSimple: ImageVector
    get() {
        if (_CropSimple != null) {
            return _CropSimple!!
        }
        _CropSimple = ImageVector.Builder(
            name = "CropSimple",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(64f, 14.3f, 64f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-32f, 0f)
                curveTo(14.3f, 64f, 0f, 78.3f, 0f, 96f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(208f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-208f, 0f)
                lineToRelative(0f, -352f)
                close()
                moveTo(384f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-208f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(208f, 0f)
                lineToRelative(0f, 352f)
                close()
            }
        }.build()
        return _CropSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CropSimple: ImageVector? = null
