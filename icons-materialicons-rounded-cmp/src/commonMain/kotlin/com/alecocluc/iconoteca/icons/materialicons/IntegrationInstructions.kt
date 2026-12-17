package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.IntegrationInstructions: ImageVector
    get() {
        if (_IntegrationInstructions != null) {
            return _IntegrationInstructions!!
        }
        _IntegrationInstructions = ImageVector.Builder(
            name = "IntegrationInstructions",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineToRelative(-4.18f)
                curveTo(14.4f, 1.84f, 13.3f, 1f, 12f, 1f)
                reflectiveCurveToRelative(-2.4f, 0.84f, -2.82f, 2f)
                horizontalLineTo(5f)
                curveToRelative(-0.14f, 0f, -0.27f, 0.01f, -0.4f, 0.04f)
                arcToRelative(2.008f, 2.008f, 0f, false, false, -1.44f, 1.19f)
                curveToRelative(-0.1f, 0.23f, -0.16f, 0.49f, -0.16f, 0.77f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 0.27f, 0.06f, 0.54f, 0.16f, 0.78f)
                reflectiveCurveToRelative(0.25f, 0.45f, 0.43f, 0.64f)
                curveToRelative(0.27f, 0.27f, 0.62f, 0.47f, 1.01f, 0.55f)
                curveToRelative(0.13f, 0.02f, 0.26f, 0.03f, 0.4f, 0.03f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-8.7f, 11.88f)
                curveToRelative(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0f)
                lineToRelative(-2.17f, -2.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineToRelative(2.17f, -2.17f)
                curveToRelative(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineTo(8.83f, 12f)
                lineToRelative(1.46f, 1.46f)
                curveToRelative(0.39f, 0.39f, 0.4f, 1.03f, 0.01f, 1.42f)
                close()
                moveTo(12f, 4.25f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f)
                close()
                moveToRelative(1.7f, 10.63f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineTo(15.17f, 12f)
                lineToRelative(-1.47f, -1.47f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                curveToRelative(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0f)
                lineToRelative(2.17f, 2.17f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineToRelative(-2.17f, 2.17f)
                curveToRelative(-0.39f, 0.4f, -1.03f, 0.4f, -1.42f, 0.01f)
                close()
            }
        }.build()
        return _IntegrationInstructions!!
    }

@Suppress("ObjectPropertyName")
private var _IntegrationInstructions: ImageVector? = null
