package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.MoneyBillAlt: ImageVector
    get() {
        if (_MoneyBillAlt != null) {
            return _MoneyBillAlt!!
        }
        _MoneyBillAlt = ImageVector.Builder(
            name = "MoneyBillAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 112f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(0f, 160f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(288f, 0f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(0f, -160f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(-288f, 0f)
                close()
                moveTo(0f, 128f)
                curveTo(0f, 92.7f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 128f)
                close()
                moveToRelative(256f, 16f)
                arcToRelative(112f, 112f, 0f, true, true, 0f, 224f)
                arcToRelative(112f, 112f, 0f, true, true, 0f, -224f)
                close()
                moveToRelative(-16f, 44f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                curveToRelative(0f, 9.7f, 6.9f, 17.7f, 16f, 19.6f)
                lineToRelative(0f, 48.4f)
                lineToRelative(-4f, 0f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                reflectiveCurveToRelative(9f, 20f, 20f, 20f)
                lineToRelative(48f, 0f)
                curveToRelative(11f, 0f, 20f, -9f, 20f, -20f)
                reflectiveCurveToRelative(-9f, -20f, -20f, -20f)
                lineToRelative(-4f, 0f)
                lineToRelative(0f, -68f)
                curveToRelative(0f, -11f, -9f, -20f, -20f, -20f)
                lineToRelative(-16f, 0f)
                close()
            }
        }.build()
        return _MoneyBillAlt!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyBillAlt: ImageVector? = null
