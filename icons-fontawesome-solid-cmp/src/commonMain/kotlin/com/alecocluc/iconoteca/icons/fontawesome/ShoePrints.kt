package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShoePrints: ImageVector
    get() {
        if (_ShoePrints != null) {
            return _ShoePrints!!
        }
        _ShoePrints = ImageVector.Builder(
            name = "ShoePrints",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(296f, 192f)
                curveToRelative(-21.1f, -12.1f, -42.3f, -24.2f, -72f, -29.3f)
                lineToRelative(0f, -140.3f)
                curveTo(257.7f, 13f, 311.4f, 0f, 352f, 0f)
                curveTo(448f, 0f, 576f, 48f, 576f, 128f)
                reflectiveCurveToRelative(-119.6f, 96f, -176f, 96f)
                curveToRelative(-48f, 0f, -76f, -16f, -104f, -32f)
                close()
                moveTo(128f, 32f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-48f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                reflectiveCurveToRelative(28.7f, -64f, 64f, -64f)
                close()
                moveTo(232f, 320f)
                curveToRelative(28f, -16f, 56f, -32f, 104f, -32f)
                curveToRelative(56.4f, 0f, 176f, 16f, 176f, 96f)
                reflectiveCurveTo(384f, 512f, 288f, 512f)
                curveToRelative(-40.5f, 0f, -94.3f, -13f, -128f, -22.4f)
                lineToRelative(0f, -140.3f)
                curveToRelative(29.7f, -5.2f, 50.9f, -17.3f, 72f, -29.4f)
                close()
                moveTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                reflectiveCurveToRelative(28.7f, -64f, 64f, -64f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-48f, 0f)
                close()
            }
        }.build()
        return _ShoePrints!!
    }

@Suppress("ObjectPropertyName")
private var _ShoePrints: ImageVector? = null
