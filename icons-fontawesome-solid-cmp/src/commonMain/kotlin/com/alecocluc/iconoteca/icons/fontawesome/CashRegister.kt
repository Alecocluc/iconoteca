package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CashRegister: ImageVector
    get() {
        if (_CashRegister != null) {
            return _CashRegister!!
        }
        _CashRegister = ImageVector.Builder(
            name = "CashRegister",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 0f)
                curveTo(60.7f, 0f, 32f, 28.7f, 32f, 64f)
                reflectiveCurveToRelative(28.7f, 64f, 64f, 64f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-57f, 0f)
                curveToRelative(-31.6f, 0f, -58.5f, 23.1f, -63.3f, 54.4f)
                lineTo(1.1f, 364.1f)
                curveTo(0.4f, 368.8f, 0f, 373.6f, 0f, 378.4f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -69.6f)
                curveToRelative(0f, -4.8f, -0.4f, -9.6f, -1.1f, -14.4f)
                lineTo(488.2f, 214.4f)
                curveTo(483.5f, 183.1f, 456.6f, 160f, 425f, 160f)
                lineToRelative(-217f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(48f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                reflectiveCurveTo(291.3f, 0f, 256f, 0f)
                lineTo(96f, 0f)
                close()
                moveToRelative(0f, 48f)
                lineToRelative(160f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineTo(96f, 80f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                close()
                moveTo(64f, 424f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(336f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(88f, 448f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveToRelative(48f, -160f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                close()
                moveToRelative(120f, -24f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                close()
                moveTo(160f, 344f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                close()
                moveTo(328f, 240f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                close()
                moveTo(256f, 344f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                close()
                moveTo(424f, 240f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                close()
                moveTo(352f, 344f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                close()
            }
        }.build()
        return _CashRegister!!
    }

@Suppress("ObjectPropertyName")
private var _CashRegister: ImageVector? = null
