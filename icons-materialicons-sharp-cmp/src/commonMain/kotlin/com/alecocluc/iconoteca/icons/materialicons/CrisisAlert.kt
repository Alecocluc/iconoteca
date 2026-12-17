package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CrisisAlert: ImageVector
    get() {
        if (_CrisisAlert != null) {
            return _CrisisAlert!!
        }
        _CrisisAlert = ImageVector.Builder(
            name = "CrisisAlert",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 2.5f)
                curveToRelative(0f, 1.06f, -0.75f, 3.64f, -1.19f, 5.04f)
                arcToRelative(1.375f, 1.375f, 0f, false, true, -2.62f, 0f)
                curveTo(10.25f, 6.14f, 9.5f, 3.56f, 9.5f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(12f, 10f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(4.08f, -4.89f)
                curveToRelative(0.18f, -0.75f, 0.33f, -1.47f, 0.39f, -2.06f)
                arcTo(9.996f, 9.996f, 0f, false, true, 22f, 12f)
                curveToRelative(0f, 5.52f, -4.48f, 10f, -10f, 10f)
                reflectiveCurveTo(2f, 17.52f, 2f, 12f)
                curveToRelative(0f, -3.92f, 2.25f, -7.31f, 5.53f, -8.95f)
                curveToRelative(0.07f, 0.59f, 0.21f, 1.32f, 0.39f, 2.06f)
                arcTo(8.028f, 8.028f, 0f, false, false, 4f, 12f)
                curveToRelative(0f, 4.42f, 3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                curveToRelative(0f, -2.93f, -1.58f, -5.49f, -3.92f, -6.89f)
                close()
                moveTo(18f, 12f)
                curveToRelative(0f, 3.31f, -2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                curveToRelative(0f, -2f, 0.98f, -3.77f, 2.48f, -4.86f)
                curveToRelative(0.23f, 0.81f, 0.65f, 2.07f, 0.65f, 2.07f)
                curveTo(8.43f, 9.93f, 8f, 10.92f, 8f, 12f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                curveToRelative(0f, -1.08f, -0.43f, -2.07f, -1.13f, -2.79f)
                curveToRelative(0f, 0f, 0.41f, -1.22f, 0.65f, -2.07f)
                arcTo(5.998f, 5.998f, 0f, false, true, 18f, 12f)
                close()
            }
        }.build()
        return _CrisisAlert!!
    }

@Suppress("ObjectPropertyName")
private var _CrisisAlert: ImageVector? = null
