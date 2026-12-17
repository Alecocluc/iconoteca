package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonBiking: ImageVector
    get() {
        if (_PersonBiking != null) {
            return _PersonBiking!!
        }
        _PersonBiking = ImageVector.Builder(
            name = "PersonBiking",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
                moveToRelative(27.2f, 64f)
                lineToRelative(-61.8f, -48.8f)
                curveToRelative(-17.3f, -13.6f, -41.7f, -13.8f, -59.1f, -0.3f)
                lineToRelative(-83.1f, 64.2f)
                curveToRelative(-30.7f, 23.8f, -28.5f, 70.8f, 4.3f, 91.6f)
                lineTo(256f, 305.1f)
                lineTo(256f, 416f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -10.7f, -5.3f, -20.7f, -14.2f, -26.6f)
                lineTo(263f, 232.9f)
                lineTo(323.3f, 184.4f)
                lineTo(364f, 217f)
                curveToRelative(5.7f, 4.5f, 12.7f, 7f, 20f, 7f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-52.8f, 0f)
                close()
                moveTo(112f, 512f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                close()
                moveToRelative(352f, 0f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                close()
            }
        }.build()
        return _PersonBiking!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBiking: ImageVector? = null
