package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChildCombatant: ImageVector
    get() {
        if (_ChildCombatant != null) {
            return _ChildCombatant!!
        }
        _ChildCombatant = ImageVector.Builder(
            name = "ChildCombatant",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176.5f, 128f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, -128f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, 128f)
                close()
                moveToRelative(-16f, 352f)
                lineToRelative(0f, -96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -192.2f)
                lineToRelative(20.9f, 33.2f)
                curveToRelative(9.4f, 15f, 29.2f, 19.4f, 44.1f, 10f)
                reflectiveCurveToRelative(19.4f, -29.2f, 10f, -44.1f)
                lineToRelative(-39.9f, -63.3f)
                curveTo(266.8f, 184f, 223.3f, 160f, 176.5f, 160f)
                reflectiveCurveTo(86.2f, 184f, 61.3f, 223.6f)
                lineTo(21.4f, 287f)
                curveToRelative(-9.4f, 15f, -4.9f, 34.7f, 10f, 44.1f)
                reflectiveCurveToRelative(34.7f, 4.9f, 44.1f, -10f)
                lineToRelative(20.9f, -33.2f)
                lineToRelative(0f, 192.2f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                close()
                moveTo(448.5f, 0f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                lineToRelative(0f, 100.3f)
                curveToRelative(-9.6f, 5.5f, -16f, 15.9f, -16f, 27.7f)
                lineToRelative(0f, 32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(59.5f, 0f)
                curveToRelative(10.4f, 0f, 18f, -9.8f, 15.5f, -19.9f)
                lineToRelative(-23f, -92.1f)
                lineToRelative(44f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -26.7f)
                lineToRelative(53.1f, -17.7f)
                curveToRelative(6.5f, -2.2f, 10.9f, -8.3f, 10.9f, -15.2f)
                lineToRelative(0f, -84.5f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 56f)
                lineToRelative(-16f, 5.3f)
                lineToRelative(0f, -109.3f)
                curveToRelative(0f, -11.8f, -6.4f, -22.2f, -16f, -27.7f)
                lineToRelative(0f, -116.3f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                close()
            }
        }.build()
        return _ChildCombatant!!
    }

@Suppress("ObjectPropertyName")
private var _ChildCombatant: ImageVector? = null
